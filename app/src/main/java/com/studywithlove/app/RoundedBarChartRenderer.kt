package com.studywithlove.app

import android.graphics.Canvas
import android.graphics.RectF
import com.github.mikephil.charting.animation.ChartAnimator
import com.github.mikephil.charting.buffer.BarBuffer
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet
import com.github.mikephil.charting.renderer.BarChartRenderer
import com.github.mikephil.charting.utils.Transformer
import com.github.mikephil.charting.utils.ViewPortHandler
import kotlin.math.max
import kotlin.math.min

/** MPAndroidChart renderer that draws compact bars with rounded corners. */
class RoundedBarChartRenderer(
    chart: BarDataProvider,
    animator: ChartAnimator,
    viewPortHandler: ViewPortHandler,
    cornerRadius: Float
) : BarChartRenderer(chart, animator, viewPortHandler) {

    private val cornerRadius: Float = max(0f, cornerRadius)

    override fun drawDataSet(canvas: Canvas, dataSet: IBarDataSet, index: Int) {
        val transformer: Transformer = mChart.getTransformer(dataSet.getAxisDependency())
        val buffer: BarBuffer = mBarBuffers[index]
        buffer.setPhases(mAnimator.getPhaseX(), mAnimator.getPhaseY())
        buffer.setDataSet(index)
        buffer.setInverted(mChart.isInverted(dataSet.getAxisDependency()))
        val barData: BarData = mChart.getBarData()
        buffer.setBarWidth(barData.getBarWidth())
        buffer.feed(dataSet)
        transformer.pointValuesToPixel(buffer.buffer)

        val singleColor = dataSet.getColors().size == 1
        if (singleColor) {
            mRenderPaint.setColor(dataSet.getColor())
        }

        val rect = RectF()
        var j = 0
        while (j < buffer.size()) {
            val left = buffer.buffer[j]
            val top = buffer.buffer[j + 1]
            val right = buffer.buffer[j + 2]
            val bottom = buffer.buffer[j + 3]
            if (!mViewPortHandler.isInBoundsLeft(right)) {
                j += 4
                continue
            }
            if (!mViewPortHandler.isInBoundsRight(left)) break
            if (!singleColor) {
                mRenderPaint.setColor(dataSet.getColor(j / 4))
            }
            rect.set(left, top, right, bottom)
            val radius = min(cornerRadius, min(rect.width(), rect.height() / 2f))
            canvas.drawRoundRect(rect, radius, radius, mRenderPaint)
            j += 4
        }
    }
}

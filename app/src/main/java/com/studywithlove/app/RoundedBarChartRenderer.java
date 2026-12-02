package com.studywithlove.app;

import android.graphics.Canvas;
import android.graphics.RectF;

import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.github.mikephil.charting.utils.Transformer;

/** MPAndroidChart renderer that draws compact bars with rounded corners. */
public final class RoundedBarChartRenderer extends BarChartRenderer {
    private final float cornerRadius;

    public RoundedBarChartRenderer(BarDataProvider chart, ChartAnimator animator,
                                   ViewPortHandler viewPortHandler, float cornerRadius) {
        super(chart, animator, viewPortHandler);
        this.cornerRadius = Math.max(0f, cornerRadius);
    }

    @Override
    protected void drawDataSet(Canvas canvas, IBarDataSet dataSet, int index) {
        Transformer transformer = mChart.getTransformer(dataSet.getAxisDependency());
        BarBuffer buffer = mBarBuffers[index];
        buffer.setPhases(mAnimator.getPhaseX(), mAnimator.getPhaseY());
        buffer.setDataSet(index);
        buffer.setInverted(mChart.isInverted(dataSet.getAxisDependency()));
        BarData barData = mChart.getBarData();
        buffer.setBarWidth(barData.getBarWidth());
        buffer.feed(dataSet);
        transformer.pointValuesToPixel(buffer.buffer);

        boolean singleColor = dataSet.getColors().size() == 1;
        if (singleColor) mRenderPaint.setColor(dataSet.getColor());

        RectF rect = new RectF();
        for (int j = 0; j < buffer.size(); j += 4) {
            float left = buffer.buffer[j];
            float top = buffer.buffer[j + 1];
            float right = buffer.buffer[j + 2];
            float bottom = buffer.buffer[j + 3];
            if (!mViewPortHandler.isInBoundsLeft(right)) continue;
            if (!mViewPortHandler.isInBoundsRight(left)) break;
            if (!singleColor) mRenderPaint.setColor(dataSet.getColor(j / 4));
            rect.set(left, top, right, bottom);
            float radius = Math.min(cornerRadius, Math.min(rect.width(), rect.height() / 2f));
            canvas.drawRoundRect(rect, radius, radius, mRenderPaint);
        }
    }
}

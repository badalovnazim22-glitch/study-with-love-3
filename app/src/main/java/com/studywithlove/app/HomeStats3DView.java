package com.studywithlove.app;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.View;

import com.google.android.filament.Engine;
import com.google.android.filament.Renderer;
import com.google.android.filament.Viewport;
import com.google.android.filament.android.UiHelper;
import com.google.android.filament.utils.ModelViewer;
import com.google.android.filament.utils.Utils;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/**
 * Renders one of the real GLB home-stat models with Filament.
 * A separate instance is used for each compact statistic card.
 */
public final class HomeStats3DView extends TextureView implements Choreographer.FrameCallback {
    private static final String TAG = "HomeStats3DView";
    private final int modelResource;
    private final int animationType;
    private ModelViewer modelViewer;
    private ValueAnimator motionAnimator;
    private boolean renderScheduled;

    static {
        Utils.INSTANCE.init();
    }

    public HomeStats3DView(Context context, int type) {
        super(context);
        this.animationType = type;
        this.modelResource = type == 0 ? R.raw.home_stats_flame
                : type == 1 ? R.raw.home_stats_books : R.raw.home_stats_trophy;
        // TextureView cannot draw a background drawable; transparency is configured via setOpaque(false).
        setOpaque(false);
        setLayerType(View.LAYER_TYPE_HARDWARE, null);
        addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
            @Override public void onViewAttachedToWindow(View v) {
                initializeViewer();
                startMotion();
                scheduleRender();
            }
            @Override public void onViewDetachedFromWindow(View v) {
                stopMotion();
                stopRender();
                // ModelViewer registers its own detach listener and releases Filament resources.
                modelViewer = null;
            }
        });
    }

    public HomeStats3DView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.animationType = 0;
        this.modelResource = R.raw.home_stats_flame;
        setOpaque(false);
        setBackgroundColor(Color.TRANSPARENT);
        setLayerType(View.LAYER_TYPE_HARDWARE, null);
    }

    private void initializeViewer() {
        if (modelViewer != null) return;
        try {
            UiHelper uiHelper = new UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK);
            uiHelper.setOpaque(false);
            modelViewer = new ModelViewer(this, Engine.create(), uiHelper, null);
            modelViewer.getView().setBlendMode(com.google.android.filament.View.BlendMode.TRANSLUCENT);
            Renderer.ClearOptions clearOptions = modelViewer.getRenderer().getClearOptions();
            clearOptions.clear = true;
            clearOptions.discard = true;
            modelViewer.getRenderer().setClearOptions(clearOptions);
            modelViewer.getScene().setSkybox(null);

            try (InputStream input = getResources().openRawResource(modelResource);
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[8192];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                modelViewer.loadModelGlb(ByteBuffer.wrap(output.toByteArray()));
                modelViewer.transformToUnitCube(new com.google.android.filament.utils.Float3(0f, 0f, -4f));
            }
        } catch (Exception | LinkageError error) {
            Log.e(TAG, "Unable to initialize 3D statistic model", error);
            if (modelViewer != null) {
                // The viewer's TextureView detach callback releases its Filament resources.
                modelViewer = null;
            }
        }
    }

    private void startMotion() {
        if (motionAnimator != null) return;
        motionAnimator = ValueAnimator.ofFloat(0f, (float) (Math.PI * 2.0));
        motionAnimator.setDuration(animationType == 0 ? 1500L : animationType == 1 ? 3600L : 4200L);
        motionAnimator.setRepeatCount(ValueAnimator.INFINITE);
        motionAnimator.setInterpolator(input -> input);
        motionAnimator.addUpdateListener(animation -> {
            float phase = (float) animation.getAnimatedValue();
            float wave = (float) Math.sin(phase);
            if (animationType == 0) {
                setScaleX(1f + 0.035f * wave);
                setScaleY(1f + 0.055f * wave);
                setRotation(1.1f * wave);
                setTranslationY(-1.0f * (wave + 1f));
            } else if (animationType == 1) {
                setRotation(1.25f * wave);
                setTranslationY(-0.7f * (wave + 1f));
            } else {
                setRotationY(5.0f * wave);
                setRotation(0.45f * wave);
            }
        });
        motionAnimator.start();
    }

    private void stopMotion() {
        if (motionAnimator != null) {
            motionAnimator.cancel();
            motionAnimator = null;
        }
        setScaleX(1f);
        setScaleY(1f);
        setRotation(0f);
        setRotationY(0f);
        setTranslationY(0f);
    }

    private void scheduleRender() {
        if (!renderScheduled && modelViewer != null && isAttachedToWindow()) {
            renderScheduled = true;
            Choreographer.getInstance().postFrameCallbackDelayed(this, 33L);
        }
    }

    private void stopRender() {
        if (renderScheduled) {
            Choreographer.getInstance().removeFrameCallback(this);
            renderScheduled = false;
        }
    }

    @Override public void doFrame(long frameTimeNanos) {
        renderScheduled = false;
        if (modelViewer == null || !isAttachedToWindow()) return;
        try {
            modelViewer.render(frameTimeNanos);
        } catch (RuntimeException error) {
            Log.e(TAG, "3D frame rendering failed", error);
            stopRender();
            return;
        }
        scheduleRender();
    }
}

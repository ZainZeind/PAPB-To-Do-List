package com.zain.todolist.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class CircularProgressView extends View {

    private Paint trackPaint;
    private Paint progressPaint;
    private Paint textPaint;
    private RectF rectF;
    private int progress = 0;
    private int trackColor = Color.parseColor("#EEE9FF");
    private int progressColor = Color.parseColor("#5F33E1");
    private int textColor = Color.WHITE;
    private float strokeWidth = 6f;
    private boolean showText = true;

    public CircularProgressView(Context context) {
        super(context);
        init();
    }

    public CircularProgressView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public CircularProgressView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        trackPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        trackPaint.setStyle(Paint.Style.STROKE);
        trackPaint.setColor(trackColor);

        progressPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        progressPaint.setStyle(Paint.Style.STROKE);
        progressPaint.setStrokeCap(Paint.Cap.ROUND);
        progressPaint.setColor(progressColor);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(textColor);

        rectF = new RectF();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();
        float size = Math.min(width, height);
        float sw = size * 0.08f; // dynamic stroke width based on size

        strokeWidth = sw;
        trackPaint.setStrokeWidth(strokeWidth);
        progressPaint.setStrokeWidth(strokeWidth);

        float padding = strokeWidth / 2 + 2;
        rectF.set(padding, padding, size - padding, size - padding);

        // Draw track
        canvas.drawArc(rectF, 0, 360, false, trackPaint);

        // Draw progress
        float sweepAngle = (progress / 100f) * 360f;
        canvas.drawArc(rectF, -90, sweepAngle, false, progressPaint);

        // Draw text
        if (showText) {
            float textSize = size * 0.22f;
            textPaint.setTextSize(textSize);
            String text = progress + "%";
            float textY = (height / 2f) - ((textPaint.descent() + textPaint.ascent()) / 2f);
            canvas.drawText(text, width / 2f, textY, textPaint);
        }
    }

    public void setProgress(int progress) {
        this.progress = Math.max(0, Math.min(100, progress));
        invalidate();
    }

    public int getProgress() {
        return progress;
    }

    public void setProgressColor(int color) {
        this.progressColor = color;
        progressPaint.setColor(color);
        invalidate();
    }

    public void setTrackColor(int color) {
        this.trackColor = color;
        trackPaint.setColor(color);
        invalidate();
    }

    public void setTextColor(int color) {
        this.textColor = color;
        textPaint.setColor(color);
        invalidate();
    }

    public void setShowText(boolean show) {
        this.showText = show;
        invalidate();
    }
}

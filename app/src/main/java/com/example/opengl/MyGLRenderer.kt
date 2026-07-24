package com.example.opengl

import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class MyGLRenderer: GLSurfaceView.Renderer {
    private lateinit var mRectangle: Rectangle
    private lateinit var mRectangle2: Rectangle2

    private lateinit var mTriangle: RectangleBegin

    private val vPMatrix = FloatArray(16)
    private val projectionMatrix = FloatArray(16)
    private val viewMatrix = FloatArray(16)

    override fun onSurfaceCreated(unused: GL10, config: EGLConfig) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f)
        mRectangle = Rectangle()
        mRectangle2 = Rectangle2()
        mTriangle = RectangleBegin()
    }

    override fun onDrawFrame(unused: GL10) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)

//        // Set camera position
//        Matrix.setLookAtM(viewMatrix, 0, 0f, 0f, 3f, 0f, 0f, 0f, 0f, 1.0f, 0.0f)
//        Matrix.multiplyMM(vPMatrix, 0, projectionMatrix, 0, viewMatrix, 0)
//
//        val scratch = FloatArray(16)
//
//        // Vẽ Rectangle 1 (Uniform color - Solid Green) ở bên trái
//        Matrix.translateM(scratch, 0, vPMatrix, 0, -0.6f, 0f, 0f)
//        mRectangle.draw(scratch)
//
//        // Vẽ Rectangle 2 (Attribute color - Gradient) ở bên phải
//        Matrix.translateM(scratch, 0, vPMatrix, 0, 0.6f, 0f, 0f)
//        mRectangle2.draw(scratch)

        mTriangle.draw()
    }

    override fun onSurfaceChanged(unused: GL10, width: Int, height: Int) {
        GLES20.glViewport(0, 0, width, height)
//        val ratio: Float = width.toFloat() / height.toFloat()
//        Matrix.orthoM(projectionMatrix, 0, -ratio, ratio, -1f, 1f, 0.1f, 10f)
    }
}

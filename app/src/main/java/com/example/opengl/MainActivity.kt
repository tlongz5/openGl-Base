package com.example.opengl

import android.opengl.GLSurfaceView
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var glView: GLSurfaceView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        // Khởi tạo GLSurfaceView
        glView = GLSurfaceView(this)

        // Yêu cầu sử dụng OpenGL ES 2.0
        glView.setEGLContextClientVersion(2)

        // Gán "họa sĩ" (Renderer) cho "khung tranh" (View)
        glView.setRenderer(MyGLRenderer())

        // Render liên tục (RENDERMODE_CONTINUOUSLY) để dải màu chạy mượt mà
        glView.renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY

        // Set View này làm giao diện chính cho Activity
        setContentView(glView)
    }

    override fun onPause() {
        super.onPause()
        glView.onPause()
    }

    override fun onResume() {
        super.onResume()
        glView.onResume()
    }
}
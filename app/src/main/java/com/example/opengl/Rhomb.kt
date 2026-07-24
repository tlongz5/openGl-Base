package com.example.opengl

import android.opengl.GLES20.glCreateProgram
import android.opengl.GLES20.glLinkProgram
import android.opengl.GLES32
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.IntBuffer

class Rhomb {


    //vertex nhan vec3
    private val vertexShaderCode = """
        #version 320 es
        
        uniform mat4 projectionMatrix;
        
        layout(location = 0) in vec3 aPos;  
        layout(location = 1) in vec4 aColor;
        
        void main(){
            gl_Position = vec4(aPos, 1.0);
        }
    """.trimIndent()

    //fragment nhan vec4
    private val fragmentShaderCode = """
        #version 320 es
        
        precision mediump float;
        
        out vec4 fragColor;
        
        void main(){
            fragColor = vec4(1.0, 0.0, 0.0, 1.0);
        }
    """.trimIndent()

    private val COORDS_PER_VERTEX = 3
    private val vertices = floatArrayOf(
        0f, 0.5f, 0.0f,
        -0.5f, -0.5f, 0.0f,
        0.5f,  -0.5f, 0.0f
    )

    private val color = floatArrayOf(0f, 1f, 0f, 0.6f)

    private var mProgram: Int = glCreateProgram().also {
        GLES32.glAttachShader(it, loadShader(GLES32.GL_VERTEX_SHADER, vertexShaderCode))
        GLES32.glAttachShader(it, loadShader(GLES32.GL_FRAGMENT_SHADER, fragmentShaderCode))
        glLinkProgram(it)
    }

    private fun loadShader(type: Int, shaderCode: String): Int{
        return GLES32.glCreateShader(type).also { shader ->
            GLES32.glShaderSource(shader, shaderCode)
            GLES32.glCompileShader(shader)
        }
    }

    private var vbo =0
    private var vao = 0

    private var vaoBuffer = IntBuffer.allocate(1)
    private var vboBuffer = IntBuffer.allocate(1)

    private var vertexBuffer = ByteBuffer.allocateDirect(vertices.size * 4).run {
        order(ByteOrder.nativeOrder())
        asFloatBuffer().apply {
            put(vertices)
            position(0)
        }
    }

    fun draw(){
        GLES32.glUseProgram(mProgram)

        GLES32.glGenVertexArrays(1, vaoBuffer)
        GLES32.glGenBuffers(1, vboBuffer)
        vao = vaoBuffer.get(0)
        vbo = vboBuffer.get(0)

        GLES32.glBindVertexArray(vao)
        GLES32.glBindBuffer(GLES32.GL_ARRAY_BUFFER, vbo)

        GLES32.glBufferData(GLES32.GL_ARRAY_BUFFER, vertices.size * 4, vertexBuffer, GLES32.GL_STATIC_DRAW)

        GLES32.glVertexAttribPointer(0, COORDS_PER_VERTEX, GLES32.GL_FLOAT, false, COORDS_PER_VERTEX * 4, 0)

        GLES32.glEnableVertexAttribArray(0)

        GLES32.glDrawArrays(GLES32.GL_TRIANGLES, 0, 3)



        // Enable vertex attribute
//        GLES32.glVertexAttribPointer(0, COORDS_PER_VERTEX, GLES32.GL_FLOAT, false, COORDS_PER_VERTEX * 4, 0)


//
//        val positionHandle = GLES20.glGetAttribLocation(mProgram, "vPosition")
//        GLES32.glEnableVertexAttribArray(positionHandle)
//        GLES32.glVertexAttribPointer(
//            positionHandle,
//            COORDS_PER_VERTEX,
//            GLES20.GL_FLOAT,
//            false,
//            COORDS_PER_VERTEX * 4,
//            vertexBuffer
//        )
//
//        GLES32.glVertexAttribPointer(1, COORDS_PER_VERTEX, GLES32.GL_FLOAT, false, COORDS_PER_VERTEX * 4, 0)
//
//        GLES20.glDisableVertexAttribArray(positionHandle)

//        GLES32

    }


}
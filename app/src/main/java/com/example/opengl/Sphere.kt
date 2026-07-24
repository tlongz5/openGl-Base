package com.example.opengl

import android.opengl.GLES20
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.nio.ShortBuffer
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

class Sphere(radius: Float = 1.0f, rings: Int = 30, sectors: Int = 30) {

    private val vertexBuffer: FloatBuffer
    private val indexBuffer: ShortBuffer
    private var mProgram: Int = 0

    private val vertexShaderCode = """
        uniform mat4 uMVPMatrix;
        attribute vec4 vPosition;
        varying vec3 vPos;
        void main() {
            gl_Position = uMVPMatrix * vPosition;
            vPos = vPosition.xyz;
        }
    """.trimIndent()

    private val fragmentShaderCode = """
        precision mediump float;
        uniform float uTime;
        varying vec3 vPos;
        void main() {
            float r = 0.5 + 0.5 * sin(uTime + vPos.x * 2.0);
            float g = 0.5 + 0.5 * sin(uTime + vPos.y * 2.0 + 2.0);
            float b = 0.5 + 0.5 * sin(uTime + vPos.z * 2.0 + 4.0);
            gl_FragColor = vec4(r, g, b, 1.0);
        }
    """.trimIndent()

    private var positionHandle: Int = 0
    private var mvpMatrixHandle: Int = 0
    private var timeHandle: Int = 0

    private val indexCount: Int

    init {
        val vertices = mutableListOf<Float>()
        val indices = mutableListOf<Short>()

        val R = 1f / (rings - 1).toFloat()
        val S = 1f / (sectors - 1).toFloat()

        for (r in 0 until rings) {
            for (s in 0 until sectors) {
                val y = sin(-PI / 2 + PI * r * R).toFloat()
                val x = cos(2 * PI * s * S).toFloat() * sin(PI * r * R).toFloat()
                val z = sin(2 * PI * s * S).toFloat() * sin(PI * r * R).toFloat()

                vertices.add(x * radius)
                vertices.add(y * radius)
                vertices.add(z * radius)
            }
        }

        for (r in 0 until rings - 1) {
            for (s in 0 until sectors - 1) {
                val first = (r * sectors + s).toShort()
                val second = (first + sectors).toShort()
                val third = (second + 1).toShort()
                val fourth = (first + 1).toShort()

                indices.add(first)
                indices.add(second)
                indices.add(third)

                indices.add(first)
                indices.add(third)
                indices.add(fourth)
            }
        }

        indexCount = indices.size

        vertexBuffer = ByteBuffer.allocateDirect(vertices.size * 4).run {
            order(ByteOrder.nativeOrder())
            asFloatBuffer().apply {
                put(vertices.toFloatArray())
                position(0)
            }
        }

        indexBuffer = ByteBuffer.allocateDirect(indices.size * 2).run {
            order(ByteOrder.nativeOrder())
            asShortBuffer().apply {
                put(indices.toShortArray())
                position(0)
            }
        }

        val vertexShader = loadShader(GLES20.GL_VERTEX_SHADER, vertexShaderCode)
        val fragmentShader = loadShader(GLES20.GL_FRAGMENT_SHADER, fragmentShaderCode)

        mProgram = GLES20.glCreateProgram().also {
            GLES20.glAttachShader(it, vertexShader)
            GLES20.glAttachShader(it, fragmentShader)
            GLES20.glLinkProgram(it)
        }
    }

    private fun loadShader(type: Int, shaderCode: String): Int {
        return GLES20.glCreateShader(type).also { shader ->
            GLES20.glShaderSource(shader, shaderCode)
            GLES20.glCompileShader(shader)
        }
    }

    fun draw(mvpMatrix: FloatArray, time: Float) {
        GLES20.glUseProgram(mProgram)

        positionHandle = GLES20.glGetAttribLocation(mProgram, "vPosition")
        GLES20.glEnableVertexAttribArray(positionHandle)
        GLES20.glVertexAttribPointer(positionHandle, 3, GLES20.GL_FLOAT, false, 3 * 4, vertexBuffer)

        mvpMatrixHandle = GLES20.glGetUniformLocation(mProgram, "uMVPMatrix")
        GLES20.glUniformMatrix4fv(mvpMatrixHandle, 1, false, mvpMatrix, 0)

        timeHandle = GLES20.glGetUniformLocation(mProgram, "uTime")
        GLES20.glUniform1f(timeHandle, time)

        GLES20.glDrawElements(GLES20.GL_TRIANGLES, indexCount, GLES20.GL_UNSIGNED_SHORT, indexBuffer)

        GLES20.glDisableVertexAttribArray(positionHandle)
    }
}

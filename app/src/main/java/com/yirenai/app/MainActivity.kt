
package com.yirenai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var taskInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(Color.rgb(245, 247, 250))
        }

        val title = TextView(this).apply {
            text = "异人 AI"
            textSize = 30f
            setTextColor(Color.rgb(30, 40, 60))
            gravity = Gravity.CENTER
        }

        val version = TextView(this).apply {
            text = "YIREN AI  V0.1"
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }

        status = TextView(this).apply {
            text = "系统状态：已启动，等待指令"
            textSize = 16f
            setTextColor(Color.rgb(20, 130, 80))
            setPadding(0, 20, 0, 20)
        }

        taskInput = EditText(this).apply {
            hint = "请输入你想让异人AI执行的任务"
            textSize = 16f
            minLines = 3
            gravity = Gravity.TOP
            setPadding(14, 14, 14, 14)
        }

        val execute = Button(this).apply {
            text = "执行任务"
            setOnClickListener {
                val task = taskInput.text.toString().trim()
                if (task.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "请先输入任务",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    status.text = "任务已接收：$task\n等待接入AI执行引擎"
                }
            }
        }

        val confirm = Button(this).apply {
            text = "关键操作确认"
            setOnClickListener {
                status.text = "目前没有待确认的操作"
            }
        }

        val mode = TextView(this).apply {
            text = "自动化模式：尽可能全自动\n关键操作：人工确认\n\n异人AI控制中心"
            textSize = 15f
            setPadding(0, 30, 0, 0)
            setTextColor(Color.DKGRAY)
        }

        root.addView(title)
        root.addView(version)
        root.addView(status)
        root.addView(taskInput)
        root.addView(execute)
        root.addView(confirm)
        root.addView(mode)

        setContentView(root)
    }
}

package ci.nsu.mobile.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.view.Gravity
import androidx.core.view.setMargins
import ci.nsu.mobile.main.R

class MainActivity : AppCompatActivity() {

    private var isColorChanged = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Создаем контейнер LinearLayout
        val linearLayout = LinearLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER  // ВЫРАВНИВАНИЕ ПО ЦЕНТРУ
            setPadding(50, 50, 50, 50)
        }

        // ТЕКСТОВОЕ ПОЛЕ (EditText)
        val editText = EditText(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,  // Ширина на весь экран
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, 30)  // Отступ снизу 30px
            }
            hint = "Введите текст здесь"  // Подсказка внутри поля
            textSize = 18f  // Размер текста
            setPadding(20, 20, 20, 20)  // Внутренние отступы

            // Добавляем рамку для красоты
            background = android.graphics.drawable.GradientDrawable().apply {
                setStroke(2, android.graphics.Color.GRAY)  // Серая рамка толщиной 2px
                cornerRadius = 8f  // Скругленные углы
            }
        }

        // КНОПКА (Button)
        val button = Button(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            text = "Нажми меня"  // Текст на кнопке
            textSize = 18f  // Размер текста
            setPadding(40, 20, 40, 20)  // Внутренние отступы

            // Устанавливаем начальный цвет (фиолетовый)
            setBackgroundColor(resources.getColor(R.color.purple_500, theme))
        }

        // Добавляем элементы в контейнер
        linearLayout.addView(editText)  // Сначала текстовое поле
        linearLayout.addView(button)    // Потом кнопка

        // Устанавливаем созданный интерфейс как содержимое активности
        setContentView(linearLayout)

        // Обработка нажатия кнопки
        button.setOnClickListener {
            // Берем текст из текстового поля
            val text = editText.text.toString()

            // Меняем цвет кнопки
            isColorChanged = !isColorChanged
            button.setBackgroundColor(
                resources.getColor(
                    if (isColorChanged) R.color.teal_200 else R.color.purple_500,
                    theme
                )
            )

            // Показываем Toast с введенным текстом (чтобы было видно)
            android.widget.Toast.makeText(this, "Вы ввели: $text", android.widget.Toast.LENGTH_SHORT).show()

            // Выводим текст в консоль
            println("Введенный текст: $text")
        }
    }
}
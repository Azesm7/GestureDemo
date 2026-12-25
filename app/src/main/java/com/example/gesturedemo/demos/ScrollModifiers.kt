package com.example.gesturedemo.demos

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import com.example.gesturedemo.R

/**
 * Двумерная прокрутка изображения внутри области просмотра 150x150 dp
 * с помощью verticalScroll и horizontalScroll.
 */
@Composable
fun ScrollModifiers(modifier: Modifier = Modifier) {
    val image: ImageBitmap = ImageBitmap.imageResource(id = R.drawable.vacation)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("ScrollModifiers: прокрутите фотографию по горизонтали и вертикали")
        Box(
            modifier = Modifier
                .padding(top = 16.dp)
                .size(150.dp)
                .verticalScroll(rememberScrollState())
                .horizontalScroll(rememberScrollState())
        ) {
            Canvas(modifier = Modifier.size(360.dp, 270.dp)) {
                drawImage(
                    image = image,
                    topLeft = Offset(x = 0f, y = 0f)
                )
            }
        }
    }
}

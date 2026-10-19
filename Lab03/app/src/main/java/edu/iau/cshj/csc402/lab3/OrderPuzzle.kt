package edu.iau.cshj.csc402.lab3

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme

@Composable
fun ChainA(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .background(Color(0xFF3DDC84))
            .padding(24.dp)
    )
}


@Composable
fun ChainB(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .padding(24.dp)
            .background(Color(0xFF3DDC84))
    )
}

@Composable
fun ChainC(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF3DDC84))
            .padding(24.dp)
    )
}


@Composable
fun ClickableThenPadding(modifier: Modifier = Modifier) {
    Text(
        "clickable, then padding",
        modifier = modifier
            .clickable { }
            .padding(16.dp)
    )
}


@Composable
fun PaddingThenClickable(modifier: Modifier = Modifier) {
    Text(
        "padding, then clickable",
        modifier = modifier
            .padding(16.dp)
            .clickable { }
    )
}

@Preview(showBackground = true)
@Composable
private fun OrderPuzzlePreview() {
    CSC402Lab3Theme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ChainA()
            ChainB()
            ChainC()
            ClickableThenPadding()
            PaddingThenClickable()
        }
    }
}

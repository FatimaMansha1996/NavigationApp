import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigationapp.data.datasource
import com.example.navigationapp.data.places




@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun HomeScreen(onNextClick: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Places") }) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            PlacesList(
                placeList = datasource().loadPlaces(),
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            )

            Button(
                onClick = onNextClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Next Page")
            }
        }
    }
}



@Composable
fun PlaceCard(places: places, modifier: Modifier=Modifier){
    Card(modifier=modifier){
        Column{
            Image(
                painter= painterResource(places.imageResourceId),
                contentDescription= stringResource(places.stringResourceId),
                modifier= Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = LocalContext.current.getString(places.stringResourceId),
                modifier= Modifier.padding(16.dp)
                    .height(90.dp),
                style= MaterialTheme.typography.headlineSmall
            )
        }
    }

}
@Composable
fun PlacesList(placeList: List<places>,modifier:Modifier=Modifier){
    LazyVerticalGrid(
        columns= GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier=modifier)
    {
        items(placeList){place->
            PlaceCard(
                places = place,
                modifier= Modifier.padding(8.dp)
            )

        }
    }

}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        onNextClick = {} // just a placeholder for preview
    )
}



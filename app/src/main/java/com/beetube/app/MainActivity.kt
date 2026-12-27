package com.beetube.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val red=Color(0xFFE53935)
private data class Video(val title:String,val channel:String,val views:String,val duration:String,val tint:Color)
private val demo=listOf(Video("Welcome to BeeTube — discover something new","BeeTube Official","12K views","8:24",Color(0xFF263238)),Video("Amazing places and stories","BeeTube Travel","8.4K views","12:10",Color(0xFF37474F)),Video("Learn something useful every day","BeeTube Learning","3.2K views","5:42",Color(0xFF455A64)))
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{BeeTube()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun BeeTube(){
 var tab by remember{mutableStateOf("Home")};var query by remember{mutableStateOf("")};var selected by remember{mutableStateOf<Video?>(null)}
 MaterialTheme(colorScheme=lightColorScheme(primary=red,secondary=Color(0xFFFFC928))){
 Scaffold(topBar={TopAppBar(title={Row(verticalAlignment=Alignment.CenterVertically){Text("🐝",fontSize=25.sp);Spacer(Modifier.width(7.dp));Text("BeeTube",fontWeight=FontWeight.ExtraBold)}},actions={IconButton(onClick={tab="Search"}){Icon(Icons.Default.Search,"Search")};IconButton(onClick={tab="Notifications"}){Icon(Icons.Default.NotificationsNone,"Notifications")};IconButton(onClick={tab="Profile"}){Icon(Icons.Default.AccountCircle,"Profile")}})},bottomBar={NavigationBar{listOf("Home","Shorts","Upload","Subscriptions","Library").forEach{item->val icon=when(item){"Home"->Icons.Default.Home;"Shorts"->Icons.Default.PlayCircle;"Upload"->Icons.Default.AddCircle;"Subscriptions"->Icons.Default.Subscriptions;else->Icons.Default.VideoLibrary};NavigationBarItem(selected=tab==item,onClick={tab=item},icon={Icon(icon,item)},label={Text(item)})}}}){
 pad->Column(Modifier.fillMaxSize().padding(pad)){when(tab){
 "Search"->{OutlinedTextField(query,{query=it},Modifier.fillMaxWidth().padding(12.dp),placeholder={Text("Search videos and channels")},leadingIcon={Icon(Icons.Default.Search,null)},singleLine=true);Feed(demo.filter{it.title.contains(query,true)||it.channel.contains(query,true)}){selected=it}}
 "Shorts"->Empty("BeeTube Shorts","Short videos will appear here.",Icons.Default.PlayCircle)
 "Upload"->Empty("Upload a video","Connect your account and video storage to publish.",Icons.Default.CloudUpload)
 "Subscriptions"->Empty("Subscriptions","Videos from channels you follow will appear here.",Icons.Default.Subscriptions)
 "Library"->Empty("Your library","History, playlists and saved videos will appear here.",Icons.Default.VideoLibrary)
 "Notifications"->Empty("Notifications","You're all caught up.",Icons.Default.Notifications)
 "Profile"->Empty("Welcome to BeeTube","Sign in to manage your channel and account.",Icons.Default.AccountCircle)
 else->Feed(demo){selected=it}
}}
 selected?.let{v->AlertDialog(onDismissRequest={selected=null},title={Text(v.title)},text={Text("Video streaming will load from the BeeTube API after backend deployment.")},confirmButton={TextButton(onClick={selected=null}){Text("Close")}})}
 }
 }
}
@Composable private fun Feed(videos:List<Video>,onClick:(Video)->Unit){LazyColumn(contentPadding=PaddingValues(bottom=12.dp)){items(videos){v->Column(Modifier.fillMaxWidth().clickable{onClick(v)}.padding(bottom=14.dp)){Box(Modifier.fillMaxWidth().height(205.dp).background(v.tint),contentAlignment=Alignment.Center){Icon(Icons.Default.PlayCircleFilled,null,tint=Color.White,modifier=Modifier.size(60.dp));Text(v.duration,color=Color.White,modifier=Modifier.align(Alignment.BottomEnd).padding(8.dp),fontSize=12.sp)};Row(Modifier.padding(14.dp),verticalAlignment=Alignment.Top){Icon(Icons.Default.AccountCircle,null,tint=Color.Gray,modifier=Modifier.size(42.dp));Spacer(Modifier.width(10.dp));Column(Modifier.weight(1f)){Text(v.title,fontWeight=FontWeight.SemiBold);Text("${v.channel} · ${v.views}",color=Color.Gray,fontSize=12.sp)};Icon(Icons.Default.MoreVert,null,tint=Color.Gray)}}}}}
@Composable private fun Empty(title:String,desc:String,icon:androidx.compose.ui.graphics.vector.ImageVector){Column(Modifier.fillMaxSize().padding(28.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){Icon(icon,null,tint=red,modifier=Modifier.size(64.dp));Spacer(Modifier.height(16.dp));Text(title,fontSize=20.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.height(8.dp));Text(desc,color=Color.Gray)}}

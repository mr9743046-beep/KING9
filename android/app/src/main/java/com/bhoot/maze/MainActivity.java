package com.bhoot.maze;
import android.app.Activity; import android.os.Bundle; import android.view.View; import android.webkit.WebView;
import android.webkit.WebChromeClient; import android.webkit.PermissionRequest; import android.content.pm.PackageManager; import android.Manifest;
public class MainActivity extends Activity{
 protected void onCreate(Bundle b){super.onCreate(b);WebView w=new WebView(this);
  w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.getSettings().setAllowFileAccess(true);
  w.getSettings().setMediaPlaybackRequiresUserGesture(false);
  /* microphone for talking with people in the game */
  w.setWebChromeClient(new WebChromeClient(){@Override public void onPermissionRequest(final PermissionRequest r){
   runOnUiThread(()->r.grant(r.getResources()));}});
  if(checkSelfPermission(Manifest.permission.RECORD_AUDIO)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO},1);
  setContentView(w);w.setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
  w.loadUrl("file:///android_asset/index.html");}}

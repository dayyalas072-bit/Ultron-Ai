package com.santhosh.skydrive;
import android.app.*;import android.os.*;import android.graphics.Color;import android.view.*;import android.widget.*;import android.text.*;import android.speech.tts.TextToSpeech;import org.json.*;import java.net.*;import java.io.*;import java.util.*;

public class MainActivity extends Activity {
 LinearLayout root,log; EditText host,port,msg; TextView status; TextToSpeech tts; String base="http://192.168.1.10:3000";
 public void onCreate(Bundle b){super.onCreate(b);tts=new TextToSpeech(this,s->{});home();}
 TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.WHITE);t.setPadding(12,10,12,10);return t;}
 Button button(String s,Runnable r){Button b=new Button(this);b.setText(s);b.setOnClickListener(v->r.run());return b;}
 void home(){root=new LinearLayout(this);root.setPadding(14,12,14,12);root.setOrientation(1);root.setBackgroundColor(Color.rgb(5,13,30));setContentView(root);
 TextView title=text("SKY-DRIVE  |  NEURON AI",23);title.setGravity(17);root.addView(title);TextView sub=text("Distributed Multi-Agent Simulation Companion",13);sub.setGravity(17);root.addView(sub);
 status=text("● Not connected to Sky-Drive server",14);status.setTextColor(0xffffb74d);root.addView(status);
 host=new EditText(this);host.setSingleLine();host.setTextColor(-1);host.setHintTextColor(0xffaaaaaa);host.setHint("Server URL e.g. http://192.168.1.10:3000");host.setText(getPreferences(0).getString("base",base));root.addView(host);
 root.addView(button("CONNECT / CHECK SERVER",()->connect()));
 LinearLayout actions=new LinearLayout(this);actions.addView(button("TELEMETRY",()->telemetry()));actions.addView(button("AI SAFETY",()->analyze()));root.addView(actions);
 log=new LinearLayout(this);log.setOrientation(1);ScrollView sc=new ScrollView(this);sc.addView(log);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
 msg=new EditText(this);msg.setSingleLine();msg.setTextColor(-1);msg.setHint("Ask Sky-Drive AI Advisor...");root.addView(msg);root.addView(button("SEND TO AI",()->chat()));
 add("SYSTEM","Connect to the computer running multi_agent_architecture/server_socket.js. The AI advisor uses offline rules on that server. This app is a companion, not the CARLA simulator."); }
 void add(String who,String s){TextView t=text(who+"\n"+s,14);t.setBackgroundColor(0xff142b49);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,5,0,5);log.addView(t,p);}
 interface Done{void run(String s);}
 void request(String path,JSONObject body,Done done){base=host.getText().toString().trim();if(!base.startsWith("http"))base="http://"+base;final String url=base+path;getPreferences(0).edit().putString("base",base).apply();new Thread(()->{String out;try{HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setConnectTimeout(4000);c.setReadTimeout(5000);c.setRequestMethod(body==null?"GET":"POST");if(body!=null){c.setDoOutput(true);c.setRequestProperty("Content-Type","application/json");c.getOutputStream().write(body.toString().getBytes("UTF-8"));}InputStream in=(c.getResponseCode()<400)?c.getInputStream():c.getErrorStream();ByteArrayOutputStream b=new ByteArrayOutputStream();byte[] buf=new byte[4096];int n;while((n=in.read(buf))>0)b.write(buf,0,n);out=b.toString("UTF-8");c.disconnect();}catch(Exception e){out="Connection error: "+e.getMessage();}final String result=out;runOnUiThread(()->done.run(result));}).start();}
 void connect(){request("/api/health",null,s->{try{JSONObject j=new JSONObject(s);status.setText("● Connected: "+j.optString("service"));status.setTextColor(0xff69f0ae);add("SERVER",s);}catch(Exception e){status.setText("● Disconnected");add("ERROR",s);}});}
 void telemetry(){request("/api/telemetry/latest",null,s->add("LATEST TELEMETRY",s));}
 void analyze(){request("/api/ai/analyze",new JSONObject(),s->{add("AI SAFETY ANALYSIS",s);try{JSONObject j=new JSONObject(s);JSONArray a=j.optJSONArray("warnings");if(a!=null&&tts!=null)tts.speak(j.optString("summary"),TextToSpeech.QUEUE_FLUSH,null,"safety");}catch(Exception ignored){}});}
 void chat(){String q=msg.getText().toString().trim();if(q.isEmpty())return;msg.setText("");add("YOU",q);JSONObject j=new JSONObject();try{j.put("message",q);}catch(Exception ignored){}request("/api/ai/chat",j,s->{try{String reply=new JSONObject(s).optString("reply",s);add("NEURON AI",reply);if(tts!=null)tts.speak(reply,TextToSpeech.QUEUE_FLUSH,null,"reply");}catch(Exception e){add("AI",s);}});}
 public void onDestroy(){if(tts!=null)tts.shutdown();super.onDestroy();}
}

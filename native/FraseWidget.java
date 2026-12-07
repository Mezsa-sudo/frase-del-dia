package com.frasedeldia.app;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FraseWidget extends AppWidgetProvider {
  @Override
  public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
    String q = "Abre la app una vez para cargar la frase de hoy";
    String w = "", t = "Frase del día";
    try {
      String raw = c.getSharedPreferences("CapacitorStorage", Context.MODE_PRIVATE).getString("widget", null);
      if (raw != null) {
        String k = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        JSONObject o = new JSONObject(raw).optJSONObject(k);
        if (o != null) { q = "“" + o.getString("q") + "”"; w = o.getString("w"); t = o.getString("t"); }
      }
    } catch (Exception e) { }
    Intent i = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
    PendingIntent pi = PendingIntent.getActivity(c, 0, i, PendingIntent.FLAG_IMMUTABLE);
    for (int id : ids) {
      RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_frase);
      v.setTextViewText(R.id.wt, t);
      v.setTextViewText(R.id.wq, q);
      v.setTextViewText(R.id.ww, w);
      v.setOnClickPendingIntent(R.id.wroot, pi);
      m.updateAppWidget(id, v);
    }
  }
}

set -e
A=android/app/src/main
mkdir -p $A/res/layout $A/res/xml $A/res/drawable
cp native/FraseWidget.java $A/java/com/frasedeldia/app/
cp native/widget_frase.xml $A/res/layout/
cp native/frase_widget_info.xml $A/res/xml/
cp native/widget_bg.xml $A/res/drawable/
mkdir -p $A/res/drawable-nodpi
cp native/w_*.png $A/res/drawable-nodpi/
cp -r native/icon/. $A/res/
sed -i 's#</application>#<receiver android:name=".FraseWidget" android:exported="true"><intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE"/></intent-filter><meta-data android:name="android.appwidget.provider" android:resource="@xml/frase_widget_info"/></receiver></application>#' $A/AndroidManifest.xml
sed -i 's#</manifest>#<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/></manifest>#' $A/AndroidManifest.xml

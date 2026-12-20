package cz.example.calendarwidget

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView

/** Jednoduchá obrazovka, jejímž jediným úkolem je vyžádat oprávnění ke čtení kalendáře. */
class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        status = findViewById(R.id.status)
        button = findViewById(R.id.grant_button)
        button.setOnClickListener { askForPermission() }

        if (savedInstanceState == null && !hasPermission()) askForPermission()
    }

    override fun onResume() {
        super.onResume()
        render()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        render()
    }

    private fun hasPermission() =
        checkSelfPermission(Manifest.permission.READ_CALENDAR) == PackageManager.PERMISSION_GRANTED

    private fun askForPermission() {
        requestPermissions(arrayOf(Manifest.permission.READ_CALENDAR), REQUEST_CALENDAR)
    }

    private fun render() {
        if (hasPermission()) {
            status.setText(R.string.main_status_ok)
            button.visibility = View.GONE
            CalendarWidgetProvider.refreshAll(this)
        } else {
            status.setText(R.string.main_status_missing)
            button.visibility = View.VISIBLE
        }
    }

    private companion object {
        const val REQUEST_CALENDAR = 100
    }
}

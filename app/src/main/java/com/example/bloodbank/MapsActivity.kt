package com.example.bloodbank

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.preference.PreferenceManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.bloodbank.model.BloodRequest
import com.example.bloodbank.model.DonationCamp
import com.google.android.gms.location.LocationServices
import com.google.firebase.firestore.FirebaseFirestore
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

class MapsActivity : AppCompatActivity() {

    private lateinit var map: MapView
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))
        
        setContentView(R.layout.activity_maps)

        map = findViewById(R.id.map)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)

        val mapController = map.controller
        mapController.setZoom(15.0)
        
        checkPermissions()
    }

    private fun checkPermissions() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1000)
        } else {
            setupLocationOverlay()
            loadAllMarkers()
        }
    }

    private fun setupLocationOverlay() {
        val locationOverlay = MyLocationNewOverlay(GpsMyLocationProvider(this), map)
        locationOverlay.enableMyLocation()
        locationOverlay.enableFollowLocation()
        map.overlays.add(locationOverlay)
    }

    private fun loadAllMarkers() {
        loadHospitalRequests()
        loadDonationCamps()
    }

    private fun loadHospitalRequests() {
        db.collection("requests").addSnapshotListener { value, error ->
            if (error != null) return@addSnapshotListener
            value?.let {
                for (doc in it.documents) {
                    val request = doc.toObject(BloodRequest::class.java) ?: continue
                    if (request.latitude != 0.0) {
                        val marker = Marker(map)
                        marker.position = GeoPoint(request.latitude, request.longitude)
                        marker.title = "🚨 URGENT: ${request.bloodGroup}"
                        marker.snippet = "Hospital: ${request.hospitalName}\nPatient: ${request.patientName}"
                        // In a real app, set a red icon here
                        map.overlays.add(marker)
                    }
                }
                map.invalidate()
            }
        }
    }

    private fun loadDonationCamps() {
        db.collection("camps").addSnapshotListener { value, error ->
            if (error != null) return@addSnapshotListener
            value?.let {
                for (doc in it.documents) {
                    val camp = doc.toObject(DonationCamp::class.java) ?: continue
                    if (camp.latitude != 0.0) {
                        val marker = Marker(map)
                        marker.position = GeoPoint(camp.latitude, camp.longitude)
                        marker.title = "⛺ Donation Camp: ${camp.name}"
                        marker.snippet = "Date: ${camp.date} at ${camp.time}\nContact: ${camp.contactPerson}"
                        // In a real app, set a different (e.g. green) icon here
                        map.overlays.add(marker)
                    }
                }
                map.invalidate()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
    }
}

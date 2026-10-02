package com.example.securambu


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.securambu.databinding.FragmentCarteBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class CarteFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentCarteBinding? = null
    private val binding get() = _binding!!
    private lateinit var mMap: GoogleMap

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCarteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager
            .findFragmentById(R.id.mapFragmentCarte) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        val casablanca = LatLng(33.5731, -7.5898)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(casablanca, 13f))
        mMap.addMarker(MarkerOptions().position(casablanca).title("Votre position"))

        listOf(
            LatLng(33.5800, -7.5950),
            LatLng(33.5670, -7.5820),
            LatLng(33.5750, -7.6000)
        ).forEach { pos ->
            mMap.addMarker(
                MarkerOptions()
                    .position(pos)
                    .title("Ambulance")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
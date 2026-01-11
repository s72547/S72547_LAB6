package com.example.s72547_lab6_task1

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {
    private lateinit var tvTitle: TextView
    private lateinit var tvUser: TextView
    private lateinit var tvTheme: TextView
    private lateinit var tvFont: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvTitle = view.findViewById(R.id.tvHomeTitle)
        tvUser = view.findViewById(R.id.tvHomeUser)
        tvTheme = view.findViewById(R.id.tvHomeTheme)
        tvFont = view.findViewById(R.id.tvHomeFont)
    }

    override fun onResume() {
        super.onResume()
        applyPrefs()
    }

    private fun applyPrefs() {
        val sp = requireActivity().getSharedPreferences(Prefs.FILE_NAME, Context.MODE_PRIVATE)
        val username = sp.getString(Prefs.KEY_USERNAME, "Guest") ?: "Guest"
        val theme = sp.getString(Prefs.KEY_THEME, "Blue") ?: "Blue"
        val fontSize = sp.getInt(Prefs.KEY_FONT_SIZE, 18)

        tvUser.text = "User: $username"
        tvTheme.text = "Theme: $theme"
        tvFont.text = "Font Size: $fontSize"

        val size = fontSize.toFloat()
        tvTitle.textSize = size
        tvUser.textSize = size
        tvTheme.textSize = size
        tvFont.textSize = size
    }
}
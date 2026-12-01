package com.example.portfolio.feature.navigation

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.portfolio.feature.models.ContactLink
import com.example.portfolio.feature.models.ContactType

/**
 * Opens a contact action based on the contact type.
 * Handles email, phone, and LinkedIn actions.
 *
 * @param context The context used to start the activity
 * @param contact The contact link containing type and value
 */
fun openContact(
    context: Context,
    contact: ContactLink
) {
    val intent = when (contact.type) {
        ContactType.EMAIL -> {
            Intent(
                Intent.ACTION_SENDTO,
                Uri.fromParts(
                    "mailto",
                    contact.value,
                    null
                )
            )
        }

        ContactType.PHONE -> {
            Intent(
                Intent.ACTION_DIAL,
                Uri.fromParts(
                    "tel",
                    contact.value.replace(" ", ""),
                    null
                )
            )
        }

        ContactType.LINKEDIN -> {
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://${contact.value}")
            )
        }
    }

    try {
        context.startActivity(intent)
    } catch (exception: ActivityNotFoundException) {
        Toast.makeText(
            context,
            "No application available to open ${contact.label}",
            Toast.LENGTH_SHORT
        ).show()
    }
}
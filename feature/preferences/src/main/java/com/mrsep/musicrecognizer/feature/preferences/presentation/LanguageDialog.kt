package com.mrsep.musicrecognizer.feature.preferences.presentation

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.mrsep.musicrecognizer.core.strings.R as StringsR

@Composable
internal fun LanguageDialog(
    onDismissClick: () -> Unit,
) {
    val currentLanguageCode = AppCompatDelegate.getApplicationLocales().toLanguageTags().ifEmpty { "system" }

    val languages = listOf(
        "system" to stringResource(StringsR.string.language_name_system),
        "en" to stringResource(StringsR.string.language_name_en),
        "uk" to stringResource(StringsR.string.language_name_uk),
        "tr" to stringResource(StringsR.string.language_name_tr)
    )

    AlertDialog(
        onDismissRequest = onDismissClick,
        title = { Text(text = stringResource(StringsR.string.language_dialog_title)) },
        confirmButton = {
            TextButton(onClick = onDismissClick) {
                Text(text = stringResource(StringsR.string.close))
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                languages.forEach { (code, name) ->
                    LanguageItem(
                        name = name,
                        selected = if (code == "system") currentLanguageCode == "system" else currentLanguageCode.startsWith(code),
                        onClick = {
                            val appLocale: LocaleListCompat = if (code == "system") {
                                LocaleListCompat.getEmptyLocaleList()
                            } else {
                                LocaleListCompat.forLanguageTags(code)
                            }
                            AppCompatDelegate.setApplicationLocales(appLocale)
                            onDismissClick()
                        }
                    )
                }
            }
        }
    )
}

@Composable
private fun LanguageItem(
    name: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

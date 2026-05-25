package com.hybrid.flowtrack.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuItemColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

data class DropdownOptions<T>(
    val value: T,
    val label: Int,
    val icon: ImageVector? = null,
    val iconDrawable: Int? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> Dropdown(
    title: String,
    placeholder: String,
    selected: T?,
    enabled: Boolean = true,
    onValueChange: (T) -> Unit,
    options: List<DropdownOptions<T>>
) {
    var expanded by remember { mutableStateOf(false) }
    val item = options.find { it.value == selected }
    ExposedDropdownMenuBox(
        modifier = Modifier
            .fillMaxWidth(),
        expanded = expanded,
        onExpandedChange = { expanded = if (enabled) !expanded else false }
    ) {
        AppTextField(
            modifier = Modifier
                .menuAnchor(
                    type = MenuAnchorType.PrimaryNotEditable,
                    enabled = true
                ),
            title = title,
            value = item?.let { stringResource(it.label) } ?: "",
            onValueChange = {},
            readOnly = true,
            bgField = LocalExtraColors.current.settingFormBg,
            titleColor = LocalExtraColors.current.settingFormLabel,
            placeholder = placeholder,
            leadingIcon = {
                item?.let {
                    it.icon?.let { icon ->
                        Icon(
                            imageVector = icon,
                            contentDescription = stringResource(item.label),
                            tint = LocalExtraColors.current.settingFormIcon
                        )

                    }
                    it.iconDrawable?.let { icon ->
                        Image(
                            painter = painterResource(icon),
                            modifier = Modifier
                                .size(30.dp),
                            contentDescription = stringResource(item.label),
                        )
                    }
                }
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Outlined.ExpandMore,
                    contentDescription = "Expanded",
                    tint = LocalExtraColors.current.settingFormIcon
                )
            }
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(stringResource(option.label)) },
                    onClick = {
                        onValueChange(option.value)
                        expanded = false
                    },
                    leadingIcon = {
                        option.icon?.let { icon ->

                        }
                        option.iconDrawable?.let { icon ->
                            Image(
                                painter = painterResource(icon),
                                contentDescription = stringResource(option.label),
                                modifier = Modifier
                                    .size(30.dp),
                            )
                        }
                    },
                    colors = MenuItemColors(
                        textColor = LocalExtraColors.current.settingFormText,
                        leadingIconColor = LocalExtraColors.current.settingFormIcon,
                        trailingIconColor = LocalExtraColors.current.settingFormIcon,
                        disabledTextColor = LocalExtraColors.current.settingFormText,
                        disabledLeadingIconColor = LocalExtraColors.current.settingFormBg,
                        disabledTrailingIconColor = LocalExtraColors.current.settingFormBg
                    )
                )
            }
        }
    }
}
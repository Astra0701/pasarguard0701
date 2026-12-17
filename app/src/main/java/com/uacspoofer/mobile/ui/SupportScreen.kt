package com.uacspoofer.mobile.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.NewReleases
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.uacspoofer.mobile.BuildConfig
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.uacspoofer.mobile.ui.theme.UacColors
import com.uacspoofer.mobile.update.AppRelease
import com.uacspoofer.mobile.update.UpdateUiState

private val SupportPurple = Color(0xFF9A72FF)
private val SupportCardBrush = Brush.linearGradient(listOf(Color(0xFF0D1A2A), Color(0xFF111B35)))

@Composable
internal fun SupportScreen(
    onMenuClick: () -> Unit,
) {
    val context = LocalContext.current
    val baseTextStyle = LocalTextStyle.current
    val localizedTextStyle = homeLocalizedFont()?.let { baseTextStyle.copy(fontFamily = it) } ?: baseTextStyle
    CompositionLocalProvider(LocalTextStyle provides localizedTextStyle) {
        ToolPageScaffold(
            accent = SupportPurple,
            header = {
                ToolPageHeader(
                    title = homeText("Support", "پشتیبانی"),
                    subtitle = homeText("Project features and developer", "قابلیت‌های برنامه و سازنده"),
                    icon = Icons.Outlined.SupportAgent,
                    accent = SupportPurple,
                    onMenuClick = onMenuClick,
                )
            },
        ) {
                item { SectionLabel(homeText("Project", "پروژه")) }
                item {
                    SupportLinkCard(
                        title = homeText("GitHub Project", "پروژه ${supportLtr("GitHub")}"),
                        address = "Astra0701/pasarguard0701",
                        icon = Icons.Outlined.NewReleases,
                        accent = SupportPurple,
                        onClick = { openExternalLink(context, "https://github.com/Astra0701/pasarguard0701") },
                    )
                }
                item { FeatureSummaryCard() }
                item { SectionLabel(homeText("Developer", "سازنده")) }
                item {
                    SupportLinkCard(
                        title = homeText("Developer", "سازنده"),
                        address = "astra0701",
                        icon = Icons.Outlined.SupportAgent,
                        accent = SupportPurple,
                        onClick = { openExternalLink(context, "https://github.com/Astra0701") },
                    )
                }
                item { Spacer(Modifier.height(8.dp).navigationBarsPadding()) }
        }
    }
}

@Composable
private fun FeatureSummaryCard() {
    val shape = RoundedCornerShape(21.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SupportCardBrush, shape)
            .border(1.dp, SupportPurple.copy(alpha = 0.22f), shape)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Text(
            homeText("What Xyron offers", "قابلیت‌های Xyron"),
            color = UacColors.TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
        val features = listOf(
            homeText("Four connection engines: Xray, Tor (WebTunnel), UAC PoW and UAC Direct.", "چهار موتور اتصال: Xray، ‏Tor با پل WebTunnel، ‏UAC PoW و ‏UAC Direct."),
            homeText("Automatic Xray setup, plus custom VLESS, VMess and Trojan configs via link, file, QR or clipboard.", "راه‌اندازی خودکار Xray و افزودن کانفیگ‌های VLESS، ‏VMess و ‏Trojan از لینک، فایل، QR یا کلیپ‌بورد."),
            homeText("Automatic connection testing and fallback, with live route and connection details.", "تست خودکار مسیرها و جایگزینی در صورت قطعی، همراه با نمایش زنده جزئیات اتصال."),
            homeText("Per-app split tunneling, VPN tunnel and local SOCKS proxy modes.", "تونل‌سازی انتخابی برای برنامه‌ها، حالت VPN و پروکسی محلی SOCKS."),
            homeText("Smart DNS, direct access for local sites, TCP Fast Open and QUIC handling.", "DNS هوشمند، دسترسی مستقیم به سایت‌های داخلی، TCP Fast Open و مدیریت QUIC."),
            homeText("Live ping, traffic, IP and country status, plus Android Quick Settings tile.", "نمایش زنده پینگ، ترافیک، IP و کشور، به‌همراه کاشی تنظیمات سریع اندروید."),
            homeText("Persian and English interface with RTL/LTR support.", "رابط فارسی و انگلیسی با پشتیبانی کامل راست‌چین و چپ‌چین."),
        )
        features.forEach { feature ->
            Row(verticalAlignment = Alignment.Top) {
                Text("•", color = SupportPurple, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.size(8.dp))
                Text(
                    feature,
                    color = UacColors.TextSecondary,
                    fontSize = 11.5.sp,
                    lineHeight = 17.sp,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun SupportLinkCard(
    title: String,
    address: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SupportCardBrush, shape)
            .border(1.dp, accent.copy(alpha = 0.22f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(39.dp).background(accent.copy(alpha = 0.13f), RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, null, tint = accent, modifier = Modifier.size(21.dp))
        }
        Spacer(Modifier.size(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = UacColors.TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(address, color = UacColors.TextSecondary, fontSize = 10.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
            Icon(
                Icons.Outlined.OpenInNew,
                homeText("Open $title", "باز کردن $title"),
                tint = accent.copy(alpha = 0.82f),
                modifier = Modifier.size(18.dp),
            )
    }
}

@Composable
internal fun AppUpdateDialog(
    state: UpdateUiState,
    onUpdate: (AppRelease) -> Unit,
    onInstall: (UpdateUiState.Ready) -> Unit,
    onDismiss: () -> Unit,
) {
    val release = when (state) {
        is UpdateUiState.Available -> state.release
        is UpdateUiState.Downloading -> state.release
        is UpdateUiState.Ready -> state.release
        is UpdateUiState.Error -> state.release
        else -> null
    } ?: return
    val downloading = state is UpdateUiState.Downloading
    val title = when (state) {
        is UpdateUiState.Downloading -> homeText("Downloading update", "در حال دانلود به‌روزرسانی")
        is UpdateUiState.Ready -> homeText("Ready to install", "آماده نصب")
        is UpdateUiState.Error -> homeText("Update interrupted", "به‌روزرسانی متوقف شد")
        else -> homeText("A new update is ready", "نسخه جدید آماده‌ست")
    }
    val description = when (state) {
        is UpdateUiState.Downloading -> homeText(
            "The APK will be saved in Downloads.",
            "فایل نصب در پوشهٔ دانلودها ذخیره می‌شود.",
        )
        is UpdateUiState.Ready -> localizedUpdateMessage(state.message)
        is UpdateUiState.Error -> localizedUpdateMessage(state.message)
        else -> homeText(
            "Version ${release.version} is available. Download it securely from the official GitHub release.",
            "نسخه ${supportLtr(release.version)} آماده‌ست. فایل از ${supportLtr("Release")} رسمی ${supportLtr("GitHub")} به‌صورت امن دانلود می‌شه.",
        )
    }

    val baseTextStyle = LocalTextStyle.current
    val localizedTextStyle = homeLocalizedFont()?.let { baseTextStyle.copy(fontFamily = it) } ?: baseTextStyle
    CompositionLocalProvider(LocalTextStyle provides localizedTextStyle) {
    Dialog(
        onDismissRequest = { if (!downloading) onDismiss() },
        properties = DialogProperties(
            dismissOnBackPress = !downloading,
            dismissOnClickOutside = !downloading,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.70f)).padding(22.dp),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 410.dp),
                shape = RoundedCornerShape(28.dp),
                color = Color(0xFF0B1625),
                border = BorderStroke(1.dp, SupportPurple.copy(alpha = 0.38f)),
                shadowElevation = 22.dp,
            ) {
                Column(Modifier.padding(21.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .background(
                                Brush.radialGradient(listOf(SupportPurple.copy(alpha = 0.34f), SupportPurple.copy(alpha = 0.10f))),
                                CircleShape,
                            )
                            .border(1.dp, SupportPurple.copy(alpha = 0.38f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            if (downloading) Icons.Outlined.Download else Icons.Outlined.NewReleases,
                            null,
                            tint = Color(0xFFC7B4FF),
                            modifier = Modifier.size(29.dp),
                        )
                    }
                    Spacer(Modifier.height(15.dp))
                    Text(title, color = UacColors.TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        description,
                        color = UacColors.TextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                    Spacer(Modifier.height(14.dp))
                    Surface(color = SupportPurple.copy(alpha = 0.10f), shape = RoundedCornerShape(12.dp)) {
                        Text(
                            "v${BuildConfig.VERSION_NAME}  →  v${release.version}",
                            color = Color(0xFFD7CAFF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
                        )
                    }
                    if (state is UpdateUiState.Downloading) {
                        Spacer(Modifier.height(17.dp))
                        if (state.progress == null) {
                            LinearProgressIndicator(
                                modifier = Modifier.fillMaxWidth().height(4.dp),
                                color = SupportPurple,
                                trackColor = Color.White.copy(alpha = 0.08f),
                            )
                        } else {
                            LinearProgressIndicator(
                                progress = { state.progress.coerceIn(0, 100) / 100f },
                                modifier = Modifier.fillMaxWidth().height(4.dp),
                                color = SupportPurple,
                                trackColor = Color.White.copy(alpha = 0.08f),
                            )
                        }
                        Spacer(Modifier.height(7.dp))
                        Text("${state.progress ?: 0}%", color = Color(0xFFD7CAFF), fontSize = 10.5.sp)
                    } else {
                        Spacer(Modifier.height(18.dp))
                        Button(
                            onClick = {
                                if (state is UpdateUiState.Ready) onInstall(state) else onUpdate(release)
                            },
                            modifier = Modifier.fillMaxWidth().height(47.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7652D5), contentColor = Color.White),
                        ) {
                            Icon(Icons.Outlined.Download, null, modifier = Modifier.size(19.dp))
                            Spacer(Modifier.size(8.dp))
                            Text(
                                when (state) {
                                    is UpdateUiState.Ready -> homeText("Install", "نصب")
                                    is UpdateUiState.Error -> homeText("Try again", "دوباره امتحان کن")
                                    else -> homeText("Download & install", "دانلود و نصب")
                                },
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                        TextButton(onClick = onDismiss) {
                            Text(
                                if (state is UpdateUiState.Ready) homeText("Close", "بستن") else homeText("Later", "بعداً"),
                                color = UacColors.TextSecondary,
                            )
                        }
                    }
                }
            }
        }
    }
    }
}

@Composable
private fun localizedUpdateMessage(message: String): String {
    if (!LocalHomePersian.current) return message
    return when {
        message == "Android installer opened. Confirm the update to finish." ->
            "نصب‌کننده ${supportLtr("Android")} باز شد. برای تکمیل به‌روزرسانی، نصب رو تأیید کن."
        message == "Allow installs from this app; the installer will open when you return." ->
            "اجازه نصب از این برنامه رو فعال کن؛ وقتی برگردی نصب‌کننده باز می‌شه."
        message == "Android installer is unavailable" -> "نصب‌کننده ${supportLtr("Android")} در دسترس نیست"
        message == "The APK was saved to Downloads. Tap Install to continue." ->
            "فایل نصب در پوشهٔ دانلودها ذخیره شد. برای ادامه «نصب» را بزنید."
        message == "The installer could not open this APK. Open it from Downloads." ->
            "نصب‌کننده فایل را باز نکرد. فایل نصب را از پوشهٔ دانلودها باز کنید."
        message == "Allow storage access to save the APK in Downloads." ->
            "برای ذخیرهٔ فایل نصب در پوشهٔ دانلودها، اجازهٔ دسترسی به حافظه را بدهید."
        message == "Could not check GitHub Releases" -> "بررسی نسخه‌های جدید ${supportLtr("GitHub")} انجام نشد"
        message == "The update could not be downloaded" -> "به‌روزرسانی دانلود نشد"
        message.startsWith("GitHub Releases returned HTTP ") ->
            "${supportLtr("GitHub Releases")} با خطای ${supportLtr("HTTP ${message.substringAfterLast(' ')}")} پاسخ داد"
        message.startsWith("Download failed (code ") ->
            "دانلود انجام نشد ${supportLtr(message.substringAfter("Download failed "))}"
        message == "Download stopped unexpectedly" -> "دانلود ناگهان متوقف شد"
        message == "The downloaded APK could not be opened" -> "فایل ${supportLtr("APK")} دانلودشده باز نشد"
        message == "Downloaded APK URI is unavailable" -> "آدرس فایل ${supportLtr("APK")} دانلودشده در دسترس نیست"
        message == "The latest release has no readable version" -> "نسخه ${supportLtr("Release")} جدید قابل تشخیص نیست"
        message.startsWith("Release ") && "does not include a signed APK" in message ->
            "این ${supportLtr("Release")} فایل ${supportLtr("APK")} امضاشده‌ی همین معماری رو نداره"
        else -> "به‌روزرسانی انجام نشد. دوباره امتحان کن."
    }
}

private fun supportLtr(value: String): String = "\u2066$value\u2069"

internal fun openExternalLink(context: Context, url: String) {
    runCatching {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
    }
}


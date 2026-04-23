package com.llimapons.rickverse.designSystem.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.ClickableText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

@Composable
fun buildAnnotatedString(
    text: String,
    vararg links: String,
    paragraphStyle: ParagraphStyle = ParagraphStyle(),
    spanStyle: SpanStyle = SpanStyle(),
    linkSpanStyle: SpanStyle = SpanStyle()
): AnnotatedString {

    val annotatedString = AnnotatedString.Builder(text)
    annotatedString.addStyle(
        style = paragraphStyle,
        start = 0,
        end = text.length
    )
    annotatedString.addStyle(
        style = spanStyle,
        start = 0,
        end = text.length
    )
    for (link in links) {
        val startIndexTerms = text.indexOf(link)
        val endIndexTerms = startIndexTerms + link.length
        annotatedString.addStyle(
            style = linkSpanStyle,
            start = startIndexTerms,
            end = endIndexTerms
        )
        annotatedString.addStringAnnotation(
            tag = "URL",
            annotation = link,
            start = startIndexTerms,
            end = endIndexTerms
        )
    }

    return annotatedString.toAnnotatedString()
}

//@Composable
//fun LegalText(onEvent: (MbLoginEvent) -> Unit) {
//    val context = LocalContext.current
//    val terms = context.getString(R.string.terms_and_conditions)
//    val privacy = context.getString(R.string.privacy_policy)
//    val text = context.getString(R.string.login_legal, terms, privacy)
//
//    val annotatedString = buildAnnotatedString(
//        text = text,
//        links = arrayOf(terms, privacy),
//        paragraphStyle = ParagraphStyle(
//            textAlign = TextAlign.Center
//        ),
//        spanStyle = SpanStyle(
//            color = colorResource(id = R.color.color_fg),
//            fontFamily = GalgoFamily,
//            fontSize = 12.sp,
//            fontWeight = FontWeight.Normal,
//            letterSpacing = 0.sp,
//        ),
//        linkSpanStyle = SpanStyle(
//            color = colorResource(id = R.color.primary_50),
//            fontFamily = GalgoFamily,
//            fontSize = 12.sp,
//            fontWeight = FontWeight.Normal,
//            letterSpacing = 0.sp
//        )
//    )
//    ClickableText(
//        modifier = Modifier
//            .fillMaxWidth(),
//        text = annotatedString,
//        onClick = { offset ->
//            annotatedString.getStringAnnotations(tag = "URL", start = offset, end = offset)
//                .firstOrNull()?.let { annotation ->
//                    when (annotation.item) {
//                        terms -> onEvent(MbLoginEvent.TermsAndConditionsPressed)
//                        privacy -> onEvent(MbLoginEvent.PrivacyPolicyPressed)
//                    }
//                }
//        }
//    )
//}
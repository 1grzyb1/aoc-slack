package ovh.snet.grzybek.aocslack

import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient

@Service
class SlackNotifier(@Value("\${aoc.slack.webhook.url}") private val webhookUrl: String) {

    private val client = WebClient.create()

    fun sendSlackMessage(message: String) {
        client.post()
            .uri(webhookUrl)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(SlackMessage(message))
            .retrieve()
            .toBodilessEntity()
            .block()
    }

    data class SlackMessage(val text: String)
}

fun String.escapeSlack(): String =
    replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")

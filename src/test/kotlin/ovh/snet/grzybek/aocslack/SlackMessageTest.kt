package ovh.snet.grzybek.aocslack

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import tools.jackson.module.kotlin.jacksonObjectMapper

class SlackMessageTest {

    @Test
    fun shouldSerializeMessageWithQuotesAndNewlinesAsValidJson() {
        val json = jacksonObjectMapper().writeValueAsString(SlackNotifier.SlackMessage("*a \"b\"*\n:star:"))
        assertThat(json).isEqualTo("""{"text":"*a \"b\"*\n:star:"}""")
    }
}

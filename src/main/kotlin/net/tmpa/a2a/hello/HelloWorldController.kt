package net.tmpa.a2a.hello

import io.a2a.spec.AgentCard
import io.a2a.spec.Message
import io.a2a.spec.SendMessageResponse
import io.a2a.spec.TextPart
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloWorldController(
    private val agentCard: AgentCard,
) {

    @GetMapping("/.well-known/agent-card.json")
    fun agentCard() = agentCard

    @PostMapping("/jsonrpc")
    fun jsonRpc(request: String?): SendMessageResponse {
        val message = Message.Builder()
            .role(Message.Role.AGENT)
            .parts(TextPart("Hello, World!"))
            .build()

        return SendMessageResponse("", message)
    }
}

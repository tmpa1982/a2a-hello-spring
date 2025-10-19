package net.tmpa.a2a.hello

import io.a2a.spec.AgentCard
import io.a2a.spec.Message
import io.a2a.spec.SendMessageRequest
import io.a2a.spec.SendMessageResponse
import io.a2a.spec.TextPart
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloWorldController(
    private val agentCard: AgentCard,
) {

    @GetMapping("/.well-known/agent-card.json")
    fun agentCard() = agentCard

    @PostMapping("/jsonrpc")
    fun jsonRpc(@RequestBody request: SendMessageRequest): SendMessageResponse {
        val requestMessage = request.params.message
        val requestText = requestMessage.parts
            .mapNotNull { it as? TextPart }
            .joinToString { it.text }
        val message = Message.Builder()
            .role(requestMessage.role)
            .parts(TextPart("Hello, World! $requestText"))
            .build()

        return SendMessageResponse(request.id, message)
    }
}

package net.tmpa.a2a.hello

import io.a2a.spec.EventKind
import io.a2a.spec.JSONRPCMessage
import io.a2a.spec.Message
import io.a2a.spec.MessageSendParams
import io.a2a.spec.SendMessageRequest
import io.a2a.spec.SendMessageResponse
import io.a2a.spec.TextPart
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.web.server.test.client.TestRestTemplate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldControllerTest {
    @Autowired
    private lateinit var restTemplate: TestRestTemplate

    @Test
    fun invokesJsonRpcEndpoint() {
        val params = MessageSendParams.Builder()
            .message(
                Message.Builder()
                    .role(Message.Role.USER)
                    .parts(listOf(TextPart("Hi")))
                    .build()
            )
            .build()
        val request = SendMessageRequest.Builder()
            .jsonrpc(JSONRPCMessage.JSONRPC_VERSION)
            .method(SendMessageRequest.METHOD)
            .params(params)
            .build()

        val response = restTemplate.postForObject("/jsonrpc", request, SendMessageResponse::class.java)

        assertNotNull(response)
        assertEquals(Message.MESSAGE, response.result.kind)
        val message = response.result as Message
        val textPart = message.parts.single() as TextPart
        assertEquals("Hello, World! Hi", textPart.text)
    }
}

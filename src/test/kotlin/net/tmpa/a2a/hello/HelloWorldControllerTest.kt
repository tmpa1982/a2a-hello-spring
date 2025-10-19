package net.tmpa.a2a.hello

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.web.server.test.client.TestRestTemplate
import kotlin.test.Test
import kotlin.test.assertNotNull

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldControllerTest {
    @Autowired
    private lateinit var restTemplate: TestRestTemplate

    @Test
    fun invokesJsonRpcEndpoint() {
        val response = restTemplate.postForObject("/jsonrpc", null, String::class.java)
        assertNotNull(response)
        assert(response.contains("Hello, World!"))
    }
}

package net.tmpa.a2a.hello

import io.a2a.spec.AgentCapabilities
import io.a2a.spec.AgentCard
import io.a2a.spec.AgentInterface
import io.a2a.spec.AgentSkill
import io.a2a.spec.TransportProtocol
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class A2AConfig {
    @Bean
    fun agentCard() = AgentCard.Builder()
        .name("Hello World Agent")
        .description("An example A2A agent that says hello world.")
        .version("0.0.1")
        .url("http://localhost:8080/jsonrpc")
        .preferredTransport(TransportProtocol.JSONRPC.name)
        .additionalInterfaces(
            listOf(
                AgentInterface(
                    TransportProtocol.JSONRPC.name,
                    "http://localhost:8080/jsonrpc",
                )
            )
        )
        .defaultInputModes(listOf("text"))
        .defaultOutputModes(listOf("text"))
        .capabilities(AgentCapabilities.Builder().build())
        .skills(listOf(
            AgentSkill.Builder()
                .id("hello_world")
                .name("Hello World Skill")
                .description("A skill that responds with 'Hello, World!' to any text input.")
                .tags(listOf("hello", "world"))
                .examples(listOf("Hello", "Hi there", "Greetings"))
                .build()
        ))
        .build()
}

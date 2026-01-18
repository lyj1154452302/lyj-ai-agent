package com.lyjrepo.lyjaiagent.demo.invoke;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @author lyj
 * @time 2026/1/18 16:20
 */
@Component
public class SpringAiInvoke implements CommandLineRunner {

    @Resource
    private ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        String text = dashscopeChatModel.call(new Prompt("你好，我是鱼皮")).getResult().getOutput().getText();
        System.out.println(text);

//        DashScopeApi dashScopeApi = DashScopeApi.builder()
//                .apiKey("sk-377b08553ad44dfe8e196250ebd39fdc")
//                .build();
//        ChatModel chatModel = DashScopeChatModel.builder()
//                .dashScopeApi(dashScopeApi)
//                .build();
//
//        // 创建 Agent
//        ReactAgent agent = ReactAgent.builder()
//                .name("weather_agent")
//                .model(chatModel)
//                .instruction("You are a helpful weather forecast assistant.")
//                .build();
//
//        // 运行 Agent
//        String text = agent.call("what is the weather in Hangzhou?").getText();
//        System.out.println(text);
    }
}

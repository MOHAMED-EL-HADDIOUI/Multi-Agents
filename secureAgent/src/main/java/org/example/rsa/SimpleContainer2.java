package org.example.rsa;

import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;

public class SimpleContainer2 {
    public static void main(String[] args) throws StaleProxyException {
        Runtime runtime = Runtime.instance();
        ProfileImpl profile = new ProfileImpl();
        profile.setParameter("host", "localhost");
        AgentContainer container = runtime.createAgentContainer(profile);

        String privateKey = RsaKeyConfig.requirePrivateKeyBase64();
        AgentController agentServer = container.createNewAgent(
            "server",
            "org.example.rsa.agents.AgentServer",
            new Object[] { privateKey }
        );
        agentServer.start();
    }
}

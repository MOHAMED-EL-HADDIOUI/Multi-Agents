package org.example.aes;

import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;

public class SaimpleContainer1 {
    public static void main(String[] args) throws StaleProxyException {
        Runtime runtime = Runtime.instance();
        ProfileImpl profile = new ProfileImpl();
        profile.setParameter("host", "localhost");
        AgentContainer container = runtime.createAgentContainer(profile);

        byte[] aesKey = CryptoConfig.requireAesKey();
        AgentController agentClient = container.createNewAgent(
            "client",
            "org.example.aes.agents.AgentClient",
            new Object[] { aesKey }
        );
        agentClient.start();
    }
}

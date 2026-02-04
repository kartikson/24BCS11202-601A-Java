import java.util.*;




interface IdentityVerification {
    void verifyIdentity();
}


interface EnvironmentCheck {
    void checkEnvironment();
}


interface BehaviourMonitoring {
    void monitorBehaviour();
}




class AIIdentityVerification implements IdentityVerification {
    public void verifyIdentity() {
        System.out.println("AI-based identity verification");
    }
}

class BiometricIdentityVerification implements IdentityVerification {
    public void verifyIdentity() {
        System.out.println("Biometric identity verification");
    }
}


class AIEnvironmentCheck implements EnvironmentCheck {
    public void checkEnvironment() {
        System.out.println("AI-based environment checking");
    }
}

class HumanEnvironmentCheck implements EnvironmentCheck {
    public void checkEnvironment() {
        System.out.println("Human-assisted environment checking");
    }
}


class AIBehaviourMonitoring implements BehaviourMonitoring {
    public void monitorBehaviour() {
        System.out.println("AI-based behaviour monitoring");
    }
}

class HumanBehaviourMonitoring implements BehaviourMonitoring {
    public void monitorBehaviour() {
        System.out.println("Human-assisted behaviour monitoring");
    }
}



class ProctoringController {

    private IdentityVerification identityVerification;
    private List<EnvironmentCheck> environmentChecks;
    private List<BehaviourMonitoring> behaviourMonitors;

    public ProctoringController(
            IdentityVerification identityVerification,
            List<EnvironmentCheck> environmentChecks,
            List<BehaviourMonitoring> behaviourMonitors) {

        this.identityVerification = identityVerification;
        this.environmentChecks = environmentChecks;
        this.behaviourMonitors = behaviourMonitors;
    }

    public void startProctoring() {

        identityVerification.verifyIdentity();

        for (EnvironmentCheck env : environmentChecks) {
            env.checkEnvironment();
        }

        for (BehaviourMonitoring bm : behaviourMonitors) {
            bm.monitorBehaviour();
        }
    }
}



public class proctor {
    public static void main(String[] args) {

        
        IdentityVerification id = new BiometricIdentityVerification();

        List<EnvironmentCheck> envChecks =
                Arrays.asList(new AIEnvironmentCheck());

        List<BehaviourMonitoring> behaviour =
                Arrays.asList(new AIBehaviourMonitoring(),
                              new HumanBehaviourMonitoring());

        ProctoringController controller =
                new ProctoringController(id, envChecks, behaviour);

        controller.startProctoring();
    }
}

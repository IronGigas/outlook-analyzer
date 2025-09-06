public class DllLauncher {

    public static void main(String[] args) {
        JarClassLoader jcl = new JarClassLoader();
        try {
            jcl.invokeMain("Launch", args);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    } 
    
} 
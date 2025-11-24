package listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import model.bo.ConvertFile;

/**
 * Application Lifecycle Listener implementation class AppStartListener
 *
 */
@WebListener
public class AppStartListener implements ServletContextListener {

	private Thread workerThread;
    private ConvertFile convertFile;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        String uploadDir = sce.getServletContext().getRealPath("/uploads");

        convertFile = new ConvertFile(uploadDir);
        workerThread = new Thread(convertFile);
        workerThread.setDaemon(true);
        workerThread.start();

    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (convertFile != null) {
            convertFile.stop();
        }
    }
	
}

package com.smartcampus.application;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api/v1")
public class SmartCampusApplication extends Application {
    // Jersey auto-discovers all @Path and @Provider classes via package scan in web.xml
    // No need to manually register classes when using package scanning
}

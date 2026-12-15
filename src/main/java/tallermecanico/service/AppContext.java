package tallermecanico.service;

import tallermecanico.dao.VehiculoDao;

/** Singleton: todas las ventanas usan el mismo servicio y, por tanto, los mismos datos. */
public class AppContext {

    private static final TallerService SERVICE = new TallerService(new VehiculoDao());

    private AppContext() {
    }

    public static TallerService getService() {
        return SERVICE;
    }
}

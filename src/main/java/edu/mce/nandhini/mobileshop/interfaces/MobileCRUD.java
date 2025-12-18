package edu.mce.nandhini.mobileshop.interfaces;

import edu.mce.nandhini.mobileshop.models.Mobile;

import java.util.List;

public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updatemobile(Mobile mobile);
    int deleteMobile(Long id);
    Mobile readmobile(Long id);
}

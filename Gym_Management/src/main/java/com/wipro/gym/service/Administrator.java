package com.wipro.gym.service;

import com.wipro.gym.bean.GymBean;
import com.wipro.gym.dao.GymDAO;

public class Administrator {

    GymDAO dao = new GymDAO();

    public String addRecord(GymBean bean) {

        if (bean == null ||
            bean.getMemberName() == null ||
            bean.getJoiningDate() == null) {
            return "FAIL";
        }

        return dao.createRecord(bean);
    }
}

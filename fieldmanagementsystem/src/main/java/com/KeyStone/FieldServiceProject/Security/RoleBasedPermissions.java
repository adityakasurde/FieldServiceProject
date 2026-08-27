package com.KeyStone.FieldServiceProject.Security;

import java.util.*;

import com.KeyStone.FieldServiceProject.ENUM.Permissions;
import com.KeyStone.FieldServiceProject.ENUM.Role;

public class RoleBasedPermissions {

    public static Map<Role, Set<Permissions>> getRoleBasedPermission() {

        Map<Role, Set<Permissions>> permissions = new HashMap<>();

        permissions.put(Role.MANAGER, Set.of(

                Permissions.CREATE_USER,
                Permissions.UPDATE_USER,
                Permissions.VIEW_USER,
                Permissions.DELETE_USER,

                Permissions.CREATE_CUSTOMER,
                Permissions.UPDATE_CUSTOMER,
                Permissions.VIEW_CUSTOMER,
                Permissions.DELETE_CUSTOMER,

                Permissions.CREATE_SITE,
                Permissions.UPDATE_SITE,
                Permissions.VIEW_SITE,
                Permissions.DELETE_SITE,

                Permissions.CREATE_WO,
                Permissions.UPDATE_WO,
                Permissions.VIEW_WO,
                Permissions.ASSIGN_WO,
                Permissions.CANCEL_WO,
                Permissions.CLOSE_WO,
                Permissions.DELETE_WO,

                Permissions.ADD_PARTS,
                Permissions.UPDATE_PARTS,
                Permissions.VIEW_PARTS,
                Permissions.USE_PARTS,
                Permissions.DELETE_PARTS,

                Permissions.ADD_TIME_LOGS,
                Permissions.VIEW_TIME_LOGS,

                Permissions.VIEW_DASHBOARD,
                Permissions.VIEW_REPORT,

                Permissions.SEND_NOTIFICATIONS
        ));

        permissions.put(Role.DISPATCHER, Set.of(

                Permissions.CREATE_CUSTOMER,
                Permissions.UPDATE_CUSTOMER,
                Permissions.VIEW_CUSTOMER,

                Permissions.CREATE_SITE,
                Permissions.UPDATE_SITE,
                Permissions.VIEW_SITE,

                Permissions.CREATE_WO,
                Permissions.UPDATE_WO,
                Permissions.VIEW_WO,
                Permissions.ASSIGN_WO,
                Permissions.CANCEL_WO,

                Permissions.VIEW_DASHBOARD
        ));

        permissions.put(Role.TECHNICIAN, Set.of(

                Permissions.VIEW_WO,

                Permissions.START_WORK,
                Permissions.HOLD_WORK,
                Permissions.RESUME_WORK,
                Permissions.COMPLETE_WORK,

                Permissions.ADD_PARTS,
                Permissions.USE_PARTS,
                Permissions.VIEW_PARTS,

                Permissions.ADD_TIME_LOGS,
                Permissions.VIEW_TIME_LOGS
        ));

        permissions.put(Role.CUSTOMER, Set.of(

                Permissions.RAISE_REQUEST,
                Permissions.VIEW_OWN_REQUEST_STATUS
        ));

        return permissions;
    }
}
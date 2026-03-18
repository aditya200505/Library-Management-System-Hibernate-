package org.example.service;

import org.example.dao.AdminPermissionDao;
import org.example.dao.AdminRequestDao;
import org.example.entity.AdminPermission;
import org.example.entity.AdminRequest;
import org.example.entity.RequestStatus;
import org.example.entity.User;

import java.util.List;

public class AdminService {
    public static final String ACTION_DELETE_BOOK = "DELETE_BOOK";

    private final AdminRequestDao requestDao = new AdminRequestDao();
    private final AdminPermissionDao permissionDao = new AdminPermissionDao();

    public void requestPermission(User admin, String action) {
        requestDao.save(new AdminRequest(admin, action));
    }

    public List<AdminRequest> pendingRequests() {
        return requestDao.findPending();
    }

    public void approveRequest(Long requestId, User superAdmin) {
        AdminRequest request = requestDao.findById(requestId);
        if (request == null || request.getStatus() != RequestStatus.PENDING) {
            return;
        }
        request.setStatus(RequestStatus.APPROVED);
        request.setReviewedBy(superAdmin);
        requestDao.update(request);
        permissionDao.save(new AdminPermission(request.getAdmin(), request.getAction(), superAdmin));
    }

    public void rejectRequest(Long requestId, User superAdmin) {
        AdminRequest request = requestDao.findById(requestId);
        if (request == null || request.getStatus() != RequestStatus.PENDING) {
            return;
        }
        request.setStatus(RequestStatus.REJECTED);
        request.setReviewedBy(superAdmin);
        requestDao.update(request);
    }

    public boolean hasPermission(User admin, String action) {
        return permissionDao.findByAdminAndAction(admin, action).isPresent();
    }
}

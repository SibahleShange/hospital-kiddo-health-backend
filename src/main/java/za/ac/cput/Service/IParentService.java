package za.ac.cput.Service;

import za.ac.cput.Domain.user.Parent;

import java.util.List;

public interface IParentService extends IService<Parent,Long>{
    List<Parent> getAll();
    Parent findByEmail(String email);
    Parent updatePassword(Long userId, String newPassword);

}

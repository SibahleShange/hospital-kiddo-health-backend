package za.ac.cput.Service;

import za.ac.cput.Domain.user.Child;

import java.util.List;

public interface IChildService extends IService<Child, Long> {
    List<Child> getAll();
    List<Child> getChildrenByParent(long parentId);
}

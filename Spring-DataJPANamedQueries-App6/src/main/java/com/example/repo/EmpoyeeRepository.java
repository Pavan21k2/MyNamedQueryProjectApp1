package com.example.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.Employee;

@Repository
public interface EmpoyeeRepository extends JpaRepository<Employee, Long> {

	@Query(name = "Employee.findByDepartment ")
	public List<Employee> findByDepartment(@Param("dept") String department);
	
	@Query(name = "Employee.findBySalaryGreaterThan")
	List<Employee> findBySalaryGreaterThan(@Param("salary") double salary);

	@Query(name = "Employee.findByName")
	Employee findByName(@Param("name") String name);
	
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO emposinformation (id, name, department, salary )VALUES (:id, :name, :department,:salary)", nativeQuery = true )
			  
	 int addEmployee(@Param("id") long id, @Param("name") String name, @Param("department") String department, @Param("salary") double salary);
		
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM Employee e WHERE e.department = :dept")
	 int deleteByDepartment(@Param("dept") String department);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM Employee e WHERE e.id = :id")
	 int deleteById(@Param("id") long id);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE Employee e SET e.salary = :salary Where e.id = :id")
	
	int updateSalary(@Param("id") long id, @Param("salary") double salary);
	
	
	@Modifying
    @Transactional
    @Query("UPDATE Employee e SET e.salary = :salary WHERE e.department = :dept")
    int updateSalaryByDepartment(@Param("dept") String department, @Param("salary") double salary);

	@Modifying
	@Transactional
	@Query("UPDATE Employee e SET e.salary = :salary, e.name = :name WHERE e.department = :dept")
	int updateSalaryAndNameByDepartment(@Param("dept") String department,
	                                    @Param("salary") double salary,
	                                    @Param("name") String name);

	
}

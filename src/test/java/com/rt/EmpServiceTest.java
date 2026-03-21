    package com.rt;
    import com.rt.Repository.EmpRepo;
    import com.rt.ServiceImpl.EmpServiceImpl;
    import com.rt.dto.EmpReqDto;
    import com.rt.dto.EmpResDto;
    import com.rt.entity.Employee;
    import com.rt.mapper.EmpMapper;
    import org.junit.jupiter.api.Test;
    import org.junit.jupiter.api.extension.ExtendWith;
    import org.mockito.InjectMocks;
    import org.mockito.Mock;
    import org.mockito.junit.jupiter.MockitoExtension;
    import java.time.LocalDate;
    import java.util.List;
    import java.util.Optional;

    import static org.junit.jupiter.api.Assertions.*;
    import static org.mockito.Mockito.verify;
    import static org.mockito.Mockito.when;

    @ExtendWith(MockitoExtension.class)
    public class EmpServiceTest {
        @Mock
        EmpMapper empMapper;
        @Mock
        EmpRepo empRepo;
        @InjectMocks
        EmpServiceImpl empServiceImpl;
        @Test
        public  void addEmpTest(){
            EmpReqDto empdto = new EmpReqDto(1,"teju@gmail.com",
                    LocalDate.of(2026,3,18),45000.0);

           Employee e = new Employee();
           when(empMapper.toEmployee(empdto)).thenReturn(e);
           when(empRepo.save(e)).thenReturn(e);
           boolean ischecak= empServiceImpl.addEmp(empdto);
            assertTrue(ischecak);
            System.out.println(ischecak);
            verify(empMapper).toEmployee(empdto);
            verify(empRepo).save(e);
        }
        @Test
        public  void getllTest(){
           Employee e = new Employee(1,"aaru@gmail.com",
                   LocalDate.of(2026,3,18),true,45000.0);
           Employee e1 = new Employee(1,"sanu@gmail.com",
                    LocalDate.of(2026,3,19),true,55000.0);
           when(empRepo.findAll()).thenReturn(List.of(e,e1));
           when(empMapper.toDto(e)).thenReturn(new EmpResDto(1,"aaru@gmail.com",
                    LocalDate.of(2026,3,18),45000.0));when(empRepo.findAll()).thenReturn(List.of(e,e1));
            when(empMapper.toDto(e1)).thenReturn(
                    new EmpResDto(2, "sanu@gmail.com",
                            LocalDate.of(2026, 3, 19), 55000.0)
            );
            List<EmpResDto> emp= empServiceImpl.getAll();
           assertNotNull(emp);
           System.out.println(emp);

        }
        @Test
        public  void getAllEmpty_List(){
            Employee e = new Employee(1,"aaru@gmail.com",
                    LocalDate.of(2026,3,18),true,45000.0);
            Employee e1 = new Employee(1,"sanu@gmail.com",
                    LocalDate.of(2026,3,19),true,55000.0);
            when(empRepo.findAll()).thenReturn(List.of(e,e1));
            when(empMapper.toDto(e)).thenReturn(new EmpResDto(1,"aaru@gmail.com",
                    LocalDate.of(2026,3,18),45000.0));when(empRepo.findAll()).thenReturn(List.of(e,e1));
            when(empMapper.toDto(e1)).thenReturn(
                    new EmpResDto(2, "sanu@gmail.com",
                            LocalDate.of(2026, 3, 19), 55000.0)
            );
            List<EmpResDto>  emp = empServiceImpl.getAll();
            System.out.print(emp);
            assertFalse(emp.isEmpty());
            verify(empRepo).findAll();
        }

        @Test
        public  void getEmpByIdTesr(){
            Employee e = new Employee();
            e.setId(1);
            EmpResDto empDto = new EmpResDto(1,"teju@gmail.com",
                    LocalDate.of(2026,3,20),90000.0);

            when(empRepo.findById(1)).thenReturn(Optional.of((e)));
            when(empMapper.toDto(e)).thenReturn(empDto);
           EmpResDto dto= empServiceImpl.getByID(1);

           verify(empMapper).toDto(e);
           verify(empRepo).findById(1);
        }
    }

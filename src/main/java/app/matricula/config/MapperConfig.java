package app.matricula.config;

import app.matricula.dto.StudentDto;
import app.matricula.model.Student;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    /*public ModelMapper studentMapper(){
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.createTypeMap(Student.class, StudentDto.class)
                .addMapping(Student::getna)
    }*/
}

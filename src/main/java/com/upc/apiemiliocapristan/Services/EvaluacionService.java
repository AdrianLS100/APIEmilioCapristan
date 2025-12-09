package com.upc.apiemiliocapristan.Services;

import com.upc.apiemiliocapristan.Dtos.ReportDTO;
import com.upc.apiemiliocapristan.Interfaces.IEvaluacionService;
import com.upc.apiemiliocapristan.Repositories.EvaluacionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService implements IEvaluacionService {
    @Autowired
    private EvaluacionRepository ejcgEvaluacionRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public List<ReportDTO> listCount() {
        return modelMapper.map(ejcgEvaluacionRepository.listCount(), List.class);
    }
}

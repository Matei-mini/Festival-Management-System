package festival.controller;

import festival.model.Performance;
import festival.service.PerformanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/performances")
public class PerformanceController {
    private final PerformanceService performanceService;

    public PerformanceController(PerformanceService performanceService){
        this.performanceService = performanceService;
    }
    @GetMapping
    public List<Performance> getAll(){
        return performanceService.getAllPerformances();
    }

    @GetMapping("/{performanceId}")
    public Performance getById(@PathVariable Integer performanceId){
        return performanceService.getPerformanceById(performanceId);
    }

    @PostMapping("")
    public Performance addPerformance(@RequestBody Performance performance){
        return performanceService.save(performance);
    }

    @PutMapping("/{performanceId}")
    public Performance updatePerformance(@PathVariable Integer performanceId,@RequestBody Performance performance){
        performance.setId(performanceId);
        return performanceService.update(performance);
    }

    @DeleteMapping("/{performanceId}")
    public void deletePerformance(@PathVariable Integer performanceId){
        performanceService.delete(performanceId);
    }

}

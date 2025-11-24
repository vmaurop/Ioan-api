package loancalculator.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import loancalculator.dto.LoanRequestDto;
import loancalculator.dto.LoanResponseDto;
import loancalculator.service.LoanCalculatorService;



@Path("/loan")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoanResource {

    @Inject
    private LoanCalculatorService loanCalculatorService;

    @POST
    @Path("/calculate")
    public LoanResponseDto calculate(LoanRequestDto request) {
        return loanCalculatorService.calculateLoan(request);
    }

    @GET
    @Path("/calculate")
    public LoanResponseDto calculateGet(@QueryParam("principal") double principal,
                                        @QueryParam("annualInterestRate") double annualRate,
                                        @QueryParam("durationYears") int years) {
        LoanRequestDto req = new LoanRequestDto(principal, annualRate, years);
        return loanCalculatorService.calculateLoan(req);
    }
}

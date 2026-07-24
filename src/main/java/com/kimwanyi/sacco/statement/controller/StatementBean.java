package com.kimwanyi.sacco.statement.controller;

import com.kimwanyi.sacco.common.exception.BusinessException;
import com.kimwanyi.sacco.member.controller.MemberLoginBean;
import com.kimwanyi.sacco.member.entity.Member;
import com.kimwanyi.sacco.statement.service.StatementService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("statementBean")
@ViewScoped
public class StatementBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = Logger.getLogger(StatementBean.class.getName());

    @Inject
    private MemberLoginBean memberLoginBean;

    @Inject
    private StatementService statementService;

    public void generateStatement() {
        try {
            Member member = memberLoginBean.getLoggedInMember();
            byte[] statementPdf = statementService.generateMemberStatement(member);
            streamPdf(statementPdf, buildFileName(member));
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        } catch (IOException ex) {
            LOGGER.log(Level.SEVERE, "Member statement PDF could not be streamed.", ex);
            addMessage(FacesMessage.SEVERITY_ERROR, "Statement could not be opened. Please try again.");
        }
    }

    private void streamPdf(byte[] statementPdf, String fileName) throws IOException {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        ExternalContext externalContext = facesContext.getExternalContext();

        externalContext.responseReset();
        externalContext.setResponseContentType("application/pdf");
        externalContext.setResponseContentLength(statementPdf.length);
        externalContext.setResponseHeader("Content-Disposition", "inline; filename=\"" + fileName + "\"");

        try (OutputStream outputStream = externalContext.getResponseOutputStream()) {
            outputStream.write(statementPdf);
            outputStream.flush();
        }

        facesContext.responseComplete();
    }

    private String buildFileName(Member member) {
        String memberNumber = member == null || member.getMembershipNumber() == null
                ? "member"
                : member.getMembershipNumber();
        return "kimwanyi-sacco-statement-" + memberNumber + ".pdf";
    }

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }
}

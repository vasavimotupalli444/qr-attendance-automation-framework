package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AttendancePage;

public class AttendanceTest extends BaseTest {

    @Test
    public void testValidQR() {

        AttendancePage page =
                new AttendancePage(driver);

        page.enterQRCode("STU101");

        page.clickSubmit();

        Assert.assertEquals(
                page.getMessage(),
                "Attendance Marked Successfully"
        );
    }

    @Test
    public void testInvalidQR() {

        AttendancePage page =
                new AttendancePage(driver);

        page.enterQRCode("ABC123");

        page.clickSubmit();

        Assert.assertEquals(
                page.getMessage(),
                "Invalid QR Code"
        );
    }

    @Test
    public void testDuplicateQR() {

        AttendancePage page =
                new AttendancePage(driver);

        page.enterQRCode("STU101");

        page.clickSubmit();

        page.enterQRCode("STU101");

        page.clickSubmit();

        Assert.assertEquals(
                page.getMessage(),
                "Attendance Already Marked"
        );
    }
}
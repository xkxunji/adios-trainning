package com.neu.tourism.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

@RestController
@RequestMapping("/travel/message")
public class WeatherController {
    @GetMapping("/location/{city}")
    public String getNowLocation(@PathVariable String city) throws Exception {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://geoapi.qweather.com/v2/city/lookup?location="+city+"&key=8c1b550949fb43e39ff7378efd44636d";
        byte[] result = restTemplate.getForObject(url, byte[].class);
        String s = unzip(result);
        return s;
    }

    @GetMapping("/weather/{locationId}")
    public String getNowWeather(@PathVariable String locationId) throws Exception {
        RestTemplate restTemplate = new RestTemplate();
//        https://devapi.qweather.com/v7/weather/now?location=?&key=?
        String url = "https://devapi.qweather.com/v7/weather/now?location="+locationId+"&key=8c1b550949fb43e39ff7378efd44636d";
        byte[] result = restTemplate.getForObject(url, byte[].class);
        String s = unzip(result);
        return s;
    }

    @GetMapping("/weather/echarts/{locationId}")
    public String getEchartsWeather(@PathVariable String locationId) throws Exception {
        RestTemplate restTemplate = new RestTemplate();
//https://devapi.qweather.com/v7/weather/7d?location=101230501&key=8c1b550949fb43e39ff7378efd44636d
        String url = "https://devapi.qweather.com/v7/weather/7d?location="+locationId+"&key=8c1b550949fb43e39ff7378efd44636d";
        byte[] result = restTemplate.getForObject(url, byte[].class);
        String s = unzip(result);
        return s;
    }

    // 对gzip进行解压
    public String unzip(byte[] result) throws IOException {
        GZIPInputStream gzipInputStream = new GZIPInputStream(new ByteArrayInputStream(result));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = gzipInputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, len);
        }
        gzipInputStream.close();
        outputStream.close();
        byte[] uncompressedData = outputStream.toByteArray();

        System.out.println(new String(uncompressedData));
        return new String(uncompressedData);
    }
}

<?xml version="1.0" encoding="UTF-8"?>
<WebElementEntity>
   <description>Class block in the weekly timetable, in the column of the given day. Parameters: day, unit, time, room</description>
   <name>div_schedule_class</name>
   <tag></tag>
   <elementGuidId>a2305643-b664-4faf-92a3-5fe5965ce8e9</elementGuidId>
   <selectorCollection>
      <entry>
         <key>XPATH</key>
         <value>//div[contains(@class,'professor-schedule__desktop')]//div[contains(@class,'professor-schedule__column')][count(preceding-sibling::div[contains(@class,'professor-schedule__column')])+1=count(//div[contains(@class,'professor-schedule__desktop')]//div[contains(@class,'professor-schedule__day')][normalize-space(.)='${day}']/preceding-sibling::div[contains(@class,'professor-schedule__day')])+1]//div[contains(@class,'professor-schedule__block')][contains(@title,'${unit}') and contains(@title,'${time}') and contains(@title,'${room}')]</value>
      </entry>
   </selectorCollection>
   <selectorMethod>XPATH</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
</WebElementEntity>

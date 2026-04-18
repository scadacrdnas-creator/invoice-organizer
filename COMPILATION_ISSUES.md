# 发票整理App编译问题总结

## 项目概述
发票整理App (Invoice Organizer) - Android应用，使用Kotlin开发，包含发票识别、管理、导出等功能。

## 编译环境
- Android Gradle Plugin
- Hilt依赖注入
- Room数据库
- ViewBinding数据绑定

## 遇到的问题及解决方案

### 1. DatabaseModule类冲突
**问题**: InvoiceOrganizerApplication.kt中保留了DatabaseModule类的定义，导致与Hilt依赖注入冲突。
**解决方案**: 移除DatabaseModule类，使用Hilt的@Provides注解替代手动数据库配置。

### 2. Room迁移方法签名错误  
**问题**: MIGRATION_1_2方法缺少startVersion和endVersion参数。
**解决方案**: 修改方法签名为: `object Migration1To2 : Migration(1, 2) { override fun migrate(database: SupportSQLiteDatabase) { ... } }`

### 3. BigDecimal类型转换问题
**问题**: Invoice金额使用BigDecimal类型，但ViewModel中需要Double类型，导致类型不匹配。
**解决方案**: 全局将BigDecimal替换为Double，使用`BigDecimal(amountString).toDouble()`进行转换。

### 4. ExportFragment LiveData使用错误
**问题**: ExportFragment使用Flow.collect()观察LiveData，导致编译错误。
**解决方案**: 将collect()改为observe():
```kotlin
// 错误写法:
viewModel.startDate.collect { date -> ... }

// 正确写法:
viewModel.startDate.observe(viewLifecycleOwner) { date -> ... }
```

### 5. Fragment设置页面DataBinding兼容性问题
**问题**: fragment_settings.xml中PreferenceFragmentCompat类型在DataBinding中无法正确推断。
**解决方案**: 修改XML布局，直接指定容器ID:
```xml
<FrameLayout
    android:id="@+id/settingsFragmentContainer"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />
```

### 6. KSP插件配置冲突
**问题**: KSP插件在build.gradle.kts中配置冲突，导致编译失败。
**解决方案**: 在plugins块和dependencies块中同时禁用KSP插件。

### 7. ViewModel Factory初始化问题
**问题**: InvoiceListFragment中ViewModel工厂调用方式错误。
**解决方案**: 使用`requireActivity().application`替代`requireActivity().applicationClass.get()`。

### 8. View类型不匹配
**问题**: InvoiceViewHolder中MaterialCardView类型与View类型冲突。
**解决方案**: 将View类型从MaterialCardView改为通用的View。

## 最终状态
- 构建状态: ✅ 成功
- APK路径: app/build/outputs/apk/debug/app-debug.apk
- APK大小: ~49MB
- 剩余警告: ParseInvoiceData.kt类型警告、BatchPhotoAdapter.kt废弃API使用

## 经验总结
1. LiveData和Flow的使用要区分清楚
2. DataBinding布局文件要注意类型推断
3. ViewModel初始化要使用正确的Application上下文
4. 类型转换要统一，避免BigDecimal和Double混用

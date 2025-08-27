<template> 


    <div>
        <div class="row card-container">
            <div class="col group-card" v-for="group in groups" :key="group.groupId">
                <div class="group-info">
                
                         <div class="group-image">
                            <img :src="require('@/assets/a01.png')" alt="Group image" class="group-img" />
                        </div>

        		<div class="group-name"><a :href="'#group/' +  group.groupId"  target="_blank" class="group-link">{{ group.name }}</a></div>
		  	        		<div class="group-detail">{{ group.description }}</div>
	        		<div class="group-detail">{{ group.createdDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        groups: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.group-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.group-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.group-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.group-info {
    margin-top: 0px;
}

.group-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.group-details p {
    margin-top: 0px;
    text-align: left;
}

.group-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.group-image {
	height: 200px;

}

.group-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
